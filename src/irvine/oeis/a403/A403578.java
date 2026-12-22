package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403578 a(n) = (n^8 - 196*n^7 + 16778*n^6 - 819232*n^5 + 24953417*n^4 - 485458348*n^3 + 5889519916*n^2 - 40717623024*n + 122708062656)/576; abs(a(n)) for 0 &lt;= n &lt;= 46 are 47 distinct primes.
 * @author Gregory Morse
 */
public class A403578 extends GfSequence {

  /** Construct the sequence. */
  public A403578() {
    super(0, "(213034831-1765544986*x+6409798100*x^2-13315989916*x^3+17315355452*x^4-14433484414*x^5+7532733788*x^6-2250740378*x^7+294837593*x^8)/(1-x)^9");
  }
}
