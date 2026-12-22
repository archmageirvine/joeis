package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A355260 Triangle read by rows, T(n, k) = Bell(k) * |Stirling1(n, k)|.
 * @author Gregory Morse
 */
public class A355260 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A355260() {
    super(0, 0, 0, (n, k) ->
      Functions.BELL.z(k).multiply(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k)).abs()));
  }
}
