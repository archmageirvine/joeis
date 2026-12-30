package irvine.oeis.a392;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A392176 Array A(n,k) = (n*k-1)*(n*k-2)/2 (n&gt;=1, k&gt;=1) read by antidiagonals.
 * @author Gregory Morse
 */
public class A392176 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A392176() {
    super(1, 1, 1, -1, (n, k) -> Z.valueOf((long) n * k - 1).multiply((long) n * k - 2).divide2());
  }
}
