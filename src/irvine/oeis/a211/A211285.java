package irvine.oeis.a211;

import irvine.oeis.EqualSubstringCount;

/**
 * A211285 a(n) = number of n-lettered words in the alphabet {1, 2, 3} with as many occurrences of the substring (consecutive subword) [1, 1, 1] as of [2, 1, 2].
 * @author Gregory Morse
 */
public class A211285 extends EqualSubstringCount {

  /** Construct the sequence. */
  public A211285() {
    super(0, "123", "111", "212");
  }
}
