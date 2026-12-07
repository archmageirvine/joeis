package irvine.oeis.a265;

import irvine.oeis.transform.FactorialBaseLeadingDigitSequence;

/**
 * A265890 Array read by ascending antidiagonals: A(n,k) = A099563(A265609(n,k)), with n as row &gt;= 0, k as column &gt;= 0; the most significant digit in the factorial base representation of rising factorial n^(k) = (n+k-1)!/(n-1)!.
 * &gt;= 0; the most significant digit in the factorial base representation of rising factorial n^(k) =
 * (n+k-1)!/(n-1)!.
 * @author Gregory Morse
 */
public class A265890 extends FactorialBaseLeadingDigitSequence {

  /** Construct the sequence. */
  public A265890() {
    super(0, new A265609());
  }
}
