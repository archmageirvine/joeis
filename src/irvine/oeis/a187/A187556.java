package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A187556 Triangle read by rows of products of (signless) Stirling numbers of the first kind (A132393) and Stirling numbers of the second kind (A008277).
 * @author Gregory Morse
 */
public class A187556 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A187556() {
    super(0, 0, 0, (n, k) ->
      Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k)).abs().multiply(Functions.STIRLING2.z(Z.valueOf(n),
        Z.valueOf(k))));
  }
}
