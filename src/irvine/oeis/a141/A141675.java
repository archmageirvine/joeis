package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A141675 Triangle, T(n, k) = n*(n-k+1)/(k+1) if n mod k+1 = 0, otherwise T(n, k) = n-k+1, read by rows.
 * @author Gregory Morse
 */
public class A141675 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A141675() {
    super(1, 1, 1, (n, k) -> Z.valueOf(n - (long) k + 1).multiply(n % (k + 1L) == 0 ? n / (k + 1L) : 1));
  }
}
