package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A375577 Array read by ascending antidiagonals: A(n,k) = k^n + k*n + 1.
 * @author Gregory Morse
 */
public class A375577 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A375577() {
    super(0, 0, 0, 1, (n, k) -> Z.valueOf(k).pow(n).add(Z.valueOf(k).multiply(n)).add(1));
  }
}
