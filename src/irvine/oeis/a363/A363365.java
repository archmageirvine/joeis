package irvine.oeis.a363;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A363365 Array read by ascending antidiagonals: A(1, k) = k; for n &gt; 1, A(n, k) = (k + 1)*A(n-1, k) + k + 1 - n, with k &gt; 0.
 * @author Gregory Morse
 */
public class A363365 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A363365() {
    super(1, 1, 1, 1, (n, k) -> new Q(Z.valueOf(k).subtract(1).multiply(Z.valueOf(k).add(1).pow(Z.valueOf(n).add(1))).add(Z.valueOf(k).multiply(n)).subtract(Z.valueOf(k).square()).add(1), Z.valueOf(k).square()).toZ());
  }
}
