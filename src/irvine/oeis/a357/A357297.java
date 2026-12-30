package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A357297 T(m,n) is the number of linear extensions of n fork-join DAGs of width m, read by downward antidiagonals.
 * @author Gregory Morse
 */
public class A357297 extends LambdaTriangle {

  /** Construct the sequence. */
  public A357297() {
    super(0, 0, 0, (n, k) -> Functions.FACTORIAL.z((k + 2) * (n - k)).divide(Z.valueOf((k + 1L) * (k + 2)).pow(n - k)));
  }
}
