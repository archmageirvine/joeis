package irvine.oeis.a241;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A241016 Triangle read by rows: T(n, k) = sum of k-th row of n X n square filled with the numbers 1 through n^2 reading across rows left-to-right.
 * @author Gregory Morse
 */
public class A241016 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A241016() {
    super(1, 1, 1, (n, k) -> Integers.SINGLETON.sum(1, n, j -> Z.valueOf(k).subtract(1).multiply(n).add(j)));
  }
}
