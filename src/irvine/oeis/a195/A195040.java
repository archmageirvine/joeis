package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A195040 Square array read by antidiagonals with T(n,k) = k*n^2/4+(k-4)*((-1)^n-1)/8, n&gt;=0, k&gt;=0.
 * @author Gregory Morse
 */
public class A195040 extends LambdaArray {

  /** Construct the sequence. */
  public A195040() {
    super(0, (n, k) -> Z.valueOf(k).square().multiply(n).add((k & 1) == 0 ? 0 : 4L - n).divide(4));
  }
}
