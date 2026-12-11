package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.EgfExponentialArray;

/**
 * A293991 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f.: exp(Sum_{j=1..k+1} binomial(k,j-1)*x^j/j).
 * @author Gregory Morse
 */
public class A293991 extends EgfExponentialArray {

  /** Construct the sequence. */
  public A293991() {
    super(0, 0, 0, (n, k) -> Functions.FACTORIAL.z(n - 1).multiply(Binomial.binomial(k, n - 1)));
  }
}
