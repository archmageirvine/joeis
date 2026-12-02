package irvine.oeis.a211;

import irvine.oeis.EqualSubstringCount;

/**
 * A211286 a(n) = number of n-lettered words in the alphabet {1, 2, 3} with as many occurrences of the substring (consecutive subword) [1, 1, 1] as of [2, 1, 3].
 * @author Gregory Morse
 */
public class A211286 extends EqualSubstringCount {

  /** Construct the sequence. */
  public A211286() {
    super(0, "123", "111", "213");
  }
}
