package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A117396 Triangle, read by rows, defined by: T(n,k) = (k+1)*T(n,k+1) - Sum_{j=1..n-k-1} T(j,0)*T(n,j+k+1) for n&gt;k with T(n,n)=1 for n&gt;=0.
 * @author Gregory Morse
 */
public class A117396 extends Triangle {

  /** Construct the sequence. */
  public A117396() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0 || k == n) {
      return Z.ONE;
    }
    return get(n - 1, k).add(Functions.FACTORIAL.z(n).multiply(k).divide(Functions.FACTORIAL.z(k + 1)));
  }
}
