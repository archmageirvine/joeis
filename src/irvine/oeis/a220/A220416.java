package irvine.oeis.a220;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A220416 Table T(n,k) = ((n+k-1)*(n+k-2)/2+n)^n, n,k &gt;0 read by antidiagonals.
 * @author Gregory Morse
 */
public class A220416 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A220416() {
    super(1, 1, 1, -1, (n, k) -> new Q(Z.valueOf(n).add(k).subtract(1).multiply(Z.valueOf(n).add(k).subtract(2)), 2).add(n).pow(n).toZ());
  }
}
