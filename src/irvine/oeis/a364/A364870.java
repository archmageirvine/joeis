package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A364870 Array read by ascending antidiagonals: A(n, k) = (n + k)^n, with k &gt;= 0.
 * @author Gregory Morse
 */
public class A364870 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A364870() {
    super(0, 0, 0, 1, (n, k) -> Z.valueOf(n).add(k).pow(n));
  }
}
