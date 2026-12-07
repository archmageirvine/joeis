package irvine.oeis.a211;

import irvine.oeis.EqualSubstringCount;

/**
 * A211301 a(n) = number of n-lettered words in the alphabet {1, 2, 3} with as many occurrences of the substring (consecutive subword) [1, 2, 3] as of [2, 3, 1].
 * @author Gregory Morse
 */
public class A211301 extends EqualSubstringCount {

  /** Construct the sequence. */
  public A211301() {
    super(0, "123", "123", "231");
  }
}
