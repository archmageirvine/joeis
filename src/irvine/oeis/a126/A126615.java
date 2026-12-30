package irvine.oeis.a126;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A126615 Denominators in a harmonic triangle.
 * @author Gregory Morse
 */
public class A126615 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A126615() {
    super(1, 1, 1, (n, k) -> n.equals(k) ? Z.valueOf(n) : Z.valueOf(k).multiply(k + 1L));
  }
}
