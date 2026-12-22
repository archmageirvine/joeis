package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A187557 Triangle read by rows of products of Stirling numbers of the second kind (A008277): a(n,k) = S(n,k) S(n+1,k+1).
 * @author Gregory Morse
 */
public class A187557 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A187557() {
    super(0, 0, 0, (n, k) ->
      Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.STIRLING2.z(Z.valueOf(n)
        .add(1), Z.valueOf(k).add(1))));
  }
}
