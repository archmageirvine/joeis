package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A245251 Triangle T(a,b) read by rows: Sum_{k=1..a-1} floor(k*b/a).
 * @author Gregory Morse
 */
public class A245251 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A245251() {
    super(1, 1, 1, (n, k) -> Z.valueOf((n - 1L) * (k - 1) + Functions.GCD.l(n, k) - 1).divide2());
  }
}
