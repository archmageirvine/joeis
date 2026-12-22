package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A180013 Triangular array read by rows: T(n,k) = number of fixed points in the permutations of {1,2,...,n} that have exactly k cycles; n&gt;=1, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A180013 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A180013() {
    super(1, 0, 0, (n, k) ->
      Z.valueOf(n).add(1).multiply(Functions.STIRLING1.z(Z.valueOf(n), Z.valueOf(k)).abs()));
  }
}
