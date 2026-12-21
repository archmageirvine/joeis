package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A112295 Inverse of a double factorial related triangle.
 * @author Gregory Morse
 */
public class A112295 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A112295() {
    super(0, 0, 0, (n, k) ->
      Z.valueOf(k).equals(Z.valueOf(n)) ? Z.ONE : (Z.valueOf(k).equals(Z.valueOf(n).subtract(1)) ? Z.ONE
        .subtract(Z.TWO.multiply(n)) : Z.ZERO));
  }
}
