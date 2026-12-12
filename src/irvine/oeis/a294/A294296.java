package irvine.oeis.a294;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.oeis.triangle.EgfExponentialArray;

/**
 * A294296 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f.: exp(Sum_{j&gt;=1} sigma_k(j) * x^j).
 * @author Gregory Morse
 */
public class A294296 extends EgfExponentialArray {

  /** Construct the sequence. */
  public A294296() {
    super(0, 0, 0, (n, k) -> Functions.FACTORIAL.z(n).multiply(Jaguar.factor(n).sigma(k)));
  }
}
