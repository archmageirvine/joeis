package irvine.oeis.a092;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.util.string.English;

/**
 * A092320 "Word-factorable" numbers, or numbers k that are divisible by the number of letters in the American English word(s) for k.
 * @author Gregory Morse
 */
public class A092320 extends FilterSequence {

  /** Construct the sequence. */
  public A092320() {
    super(1, new A000027(), k -> k.mod(English.SINGLETON.toRawText(k.intValueExact()).length()) == 0);
  }
}
