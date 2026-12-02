package irvine.oeis.a211;

import irvine.oeis.EqualSubstringCount;

/**
 * A211304 a(n) = number of n-lettered words in the alphabet {1, 2, 3, 4} with as many occurrences of the substring (consecutive subword) [1, 1] as of [2, 2].
 * @author Gregory Morse
 */
public class A211304 extends EqualSubstringCount {

  /** Construct the sequence. */
  public A211304() {
    super(0, "1234", "11", "22");
  }
}
