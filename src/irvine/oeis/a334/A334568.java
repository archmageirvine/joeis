package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.EgfExponentialArray;

/**
 * A334568 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals downwards, where column k is the expansion of e.g.f. exp(-Sum_{j=1..k} x^j/j).
 * @author Gregory Morse
 */
public class A334568 extends EgfExponentialArray {

  /** Construct the sequence. */
  public A334568() {
    super(0, 0, 1, (n, k) -> n > k ? Z.ZERO : Functions.FACTORIAL.z(n - 1).negate());
  }
}
