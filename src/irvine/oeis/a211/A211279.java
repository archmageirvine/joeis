package irvine.oeis.a211;

import irvine.oeis.EqualSubstringCount;

/**
 * A211279 a(n) = number of n-lettered words in the alphabet {1, 2, 3} with as many occurrences of the substring (consecutive subword) [1, 2] as of [1, 3].
 * @author Gregory Morse
 */
public class A211279 extends EqualSubstringCount {

  /** Construct the sequence. */
  public A211279() {
    super(0, "123", "12", "13");
  }
}
