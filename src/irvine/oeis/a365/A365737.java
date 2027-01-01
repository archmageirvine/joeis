package irvine.oeis.a365;

import irvine.oeis.a000.A000010;

/**
 * A365737 Length of the longest subsequence of 1,...,n on which the Euler totient function phi A000010 is nonincreasing.
 * @author Gregory Morse
 */
public class A365737 extends A365339 {

  /** Construct the sequence. */
  public A365737() {
    super(new A000010(), true);
  }
}
