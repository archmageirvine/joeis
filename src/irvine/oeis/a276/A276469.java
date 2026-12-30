package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A276469 Triangle read by rows: T(n,k) = n-th cyclotomic polynomial evaluated at x = k and then reduced mod n.
 * @author Gregory Morse
 */
public class A276469 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A276469() {
    super(1, 1, 0, (n, k) -> Functions.CYCLOTOMIC.z(n, k).mod(Z.valueOf(n)));
  }
}
