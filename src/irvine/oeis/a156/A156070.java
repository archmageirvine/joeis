package irvine.oeis.a156;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A156070 Triangle read by rows based on the Fibonacci sequence A000045: t(n,m) = 1 + Fibonacci[n] - Fibonacci[m] - Fibonacci[n - m].
 * @author Gregory Morse
 */
public class A156070 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A156070() {
    super(0, 0, 0, (n, k) ->
      Functions.FIBONACCI.z(n).add(1).subtract(Functions.FIBONACCI.z(k))
        .subtract(Functions.FIBONACCI.z(Z.valueOf(n).subtract(k))));
  }
}
