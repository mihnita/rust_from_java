use std::fs::read_to_string;
use std::time::{SystemTime};

use icu::locale::langid;
use icu::decimal::input::Decimal;
use icu::decimal::DecimalFormatter;
use icu::segmenter::options::WordBreakOptions;
use icu::segmenter::WordSegmenter;

fn read_lines(filename: &str) -> Vec<String> {
    let mut result = Vec::new();

    for line in read_to_string(filename).unwrap().lines() {
        result.push(line.to_string())
    }

    result
}

fn main() -> Result<(), Box<dyn std::error::Error>> {
	let lines = read_lines("test/pg2600.txt");

    let langid = &langid!("en");

    let mut options = WordBreakOptions::default();
    options.content_locale = Some(langid);
    let segmenter = WordSegmenter::try_new_auto(options)?;

    let mut line_count = 0;
    let mut word_count = 0;

    let start = SystemTime::now()
        .duration_since(SystemTime::UNIX_EPOCH)?.as_nanos();
    for line in &lines {
        line_count += 1;
        let seg_iter = segmenter
            .as_borrowed()
            .segment_str(&line);
        for _seg in seg_iter {
            word_count += 1;
        }
    }
    let end = SystemTime::now()
        .duration_since(SystemTime::UNIX_EPOCH)?.as_nanos();

    let nf = DecimalFormatter::try_new(langid!("en").into(), Default::default())
        .expect("locale should be present");
    println!("ICU4X({} :: {}) : {} ns // pure Rust",
        nf.format(&Decimal::from(line_count)),
        nf.format(&Decimal::from(word_count)),
        nf.format(&Decimal::from(end - start))
    );

    Ok(())
}
