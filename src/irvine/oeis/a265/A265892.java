package irvine.oeis.a265;

import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A265892 Array read by ascending antidiagonals: A(n,k) = A265893(A265609(n,k)), with n as row &gt;= 0, k as column &gt;= 0; the number of significant digits counted without trailing zeros in the factorial base representation of rising factorial n^(k) = (n+k-1)!/(n-1)!.
 * &gt;= 0; the number of significant digits counted without trailing zeros in the factorial base representation of
 * rising factorial n^(k) = (n+k-1)!/(n-1)!.
 * @author Gregory Morse
 */
public class A265892 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A265892() {
    super(0, new A265609(), FactorialBaseDigits::significantLength);
  }
}
