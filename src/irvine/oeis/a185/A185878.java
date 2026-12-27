package irvine.oeis.a185;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A185878 Accumulation array of A185877, by antidiagonals.
 * @author Gregory Morse
 */
public class A185878 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A185878() {
    super(1, 1, 1, -1, (n, k) -> Z.valueOf(n).multiply(k).multiply(Z.valueOf(k).multiply(2L * k - 3).add(Z.valueOf(n).multiply(3L * k - 3)).add(7)).divide(6));
  }
}
