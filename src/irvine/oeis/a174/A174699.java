package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174699 Triangle read by rows: T(n,k) = 2^(2n) mod (2k+1).
 * @author Gregory Morse
 */
public class A174699 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174699() {
    super(0, 0, 0, (n, k) -> Z.FOUR.modPow(n, 2L * k + 1));
  }
}
