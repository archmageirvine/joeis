package irvine.oeis.a211;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A211235 Array of generalized Eulerian numbers C(n,k) read by antidiagonals.
 * @author Gregory Morse
 */
public class A211235 extends LambdaTriangle {

  /** Construct the sequence. */
  public A211235() {
    super(1, 1, 1, (n, k) -> Integers.SINGLETON.sum(1, k, i -> Binomial.binomial(n - i, k - i).multiply(Z.valueOf(i).pow(n - k))));
  }
}
