package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.EgfLogarithmArray;

/**
 * A308497 Square array A(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. log(1 + Sum_{j&gt;=1} binomial(j+k-1,k) * x^j/j).
 * @author Gregory Morse
 */
public class A308497 extends EgfLogarithmArray {

  /** Construct the sequence. */
  public A308497() {
    super(1, 1, 0,
      (n, k) -> Functions.FACTORIAL.z(n - 1).multiply(Binomial.binomial((long) n + k - 1, k)));
  }
}
