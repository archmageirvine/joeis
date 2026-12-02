package irvine.oeis.a211;

import irvine.oeis.EqualSubstringCount;

/**
 * A211292 a(n) = number of n-lettered words in the alphabet {1, 2, 3} with as many occurrences of the substring (consecutive subword) [1, 1, 2] as of [2, 1, 1].
 * @author Gregory Morse
 */
public class A211292 extends EqualSubstringCount {

  /** Construct the sequence. */
  public A211292() {
    super(0, "123", "112", "211");
  }
}
