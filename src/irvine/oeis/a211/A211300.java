package irvine.oeis.a211;

import irvine.oeis.EqualSubstringCount;

/**
 * A211300 a(n) = number of n-lettered words in the alphabet {1, 2, 3} with as many occurrences of the substring (consecutive subword) [1, 2, 1] as of [2, 3, 2].
 * @author Gregory Morse
 */
public class A211300 extends EqualSubstringCount {

  /** Construct the sequence. */
  public A211300() {
    super(0, "123", "121", "232");
  }
}
