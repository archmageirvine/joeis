package irvine.oeis.a211;

import irvine.oeis.EqualSubstringCount;

/**
 * A211295 a(n) = number of n-lettered words in the alphabet {1, 2, 3} with as many occurrences of the substring (consecutive subword) [1, 1, 2] as of [3, 1, 1].
 * @author Gregory Morse
 */
public class A211295 extends EqualSubstringCount {

  /** Construct the sequence. */
  public A211295() {
    super(0, "123", "112", "311");
  }
}
