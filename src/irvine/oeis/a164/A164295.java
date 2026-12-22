package irvine.oeis.a164;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A164295 Triangle T(n,k) read by rows: sum of the triangles A054521 and A051731.
 * @author Gregory Morse
 */
public class A164295 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A164295() {
    super(1, 1, 1, (n, k) ->
      (Z.valueOf(n).mod(Z.valueOf(k)).equals(Z.ZERO) ? Z.ONE : Z.ZERO).add(Functions.GCD.z(Z.valueOf(n),
        Z.valueOf(k)).equals(Z.ONE) ? Z.ONE : Z.ZERO));
  }
}
