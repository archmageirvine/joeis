package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A326934 Table of A(n,k) read by antidiagonals, where A(n,k) = (n*k) mod (n+1).
 * @author Gregory Morse
 */
public class A326934 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A326934() {
    super(1, 1, 1, -1, (n, k) -> Z.valueOf(n).multiply(k).mod(Z.valueOf(n).add(1)));
  }
}
