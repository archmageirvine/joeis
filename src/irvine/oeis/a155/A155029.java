package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A155029 Complement to A051731 with the identity matrix A023531 included.
 * @author Gregory Morse
 */
public class A155029 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A155029() {
    super(1, 1, 1, (n, k) -> n.equals(k) || n % k != 0 ? Z.ONE : Z.ZERO);
  }
}
