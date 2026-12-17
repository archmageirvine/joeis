package irvine.oeis.a003;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A003103 Number of letters in NATO phonetic alphabet: Alpha, Bravo, Charlie, Delta, Echo, Foxtrot, Golf, Hotel, India, Juliet, Kilo, Lima, Mike, November, Oscar, Papa, Quebec, Romeo, Sierra, Tango, Uniform, Victor, Whiskey, Xray, Yankee, Zulu.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A003103 extends FiniteSequence {

  private static final String[] WORDS = {
    "Alpha", "Bravo", "Charlie", "Delta", "Echo", "Foxtrot", "Golf", "Hotel", "India", "Juliet", "Kilo", "Lima", "Mike",
    "November", "Oscar", "Papa", "Quebec", "Romeo", "Sierra", "Tango", "Uniform", "Victor", "Whiskey", "Xray", "Yankee", "Zulu"
  };

  private static int chainLength(final int start) {
    int seen = 0;
    int k = start;
    while ((seen & (1 << k)) == 0) {
      seen |= 1 << k;
      final String word = WORDS[k];
      k = word.charAt(word.length() - 1) - 'a';
    }
    return Integer.bitCount(seen);
  }

  protected A003103(final boolean chains) {
    super(1, FINITE, IntStream.range(0, WORDS.length).map(k -> chains ? chainLength(k) : WORDS[k].length()).toArray());
  }

  /** Construct the sequence. */
  public A003103() {
    this(false);
  }
}
