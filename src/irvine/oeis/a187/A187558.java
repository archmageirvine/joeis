package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A187558 Triangle a(n,k) read by rows: product s(n,k)*s(n+1,k+1) of Stirling numbers of the first kind.
 * @author Gregory Morse
 */
public class A187558 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A187558() {
    super(0, 0, 0, (n, k) ->
      Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.STIRLING1.z(Z.valueOf(n)
        .add(1), Z.valueOf(k).add(1))));
  }
}
