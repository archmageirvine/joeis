package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A344646 Array read by antidiagonals T(n,k) = ((n+k+1)^2 - (n+k+1) mod 2)/4 + min(n,k) for n and k &gt;= 0.
 * @author Gregory Morse
 */
public class A344646 extends LambdaArray {

  /** Construct the sequence. */
  public A344646() {
    super(0, (n, k) -> Z.valueOf((long) n + k + 1).square().divide(4).add(Math.min(n, k)));
  }
}
