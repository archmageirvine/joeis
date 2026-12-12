package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.EgfExponentialArray;

/**
 * A293785 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. exp(Sum_{j&gt;=1} j^(k-1)*x^j).
 * @author Gregory Morse
 */
public class A293785 extends EgfExponentialArray {

  /** Construct the sequence. */
  public A293785() {
    super(0, 0, 0,
      (n, k) -> k == 0 ? Functions.FACTORIAL.z(n - 1) : Functions.FACTORIAL.z(n).multiply(Z.valueOf(n).pow(k - 1)));
  }
}
