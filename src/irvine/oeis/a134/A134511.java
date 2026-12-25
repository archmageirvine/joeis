package irvine.oeis.a134;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A134511 abs(A049310) * A128174 provided both arrays are read with offset (n,k) = (0,0).
 * @author Gregory Morse
 */
public class A134511 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A134511() {
    super(0, 0, 0, (n, k) -> ((n + k) & 1) != 0 ? Z.ZERO : Integers.SINGLETON.sum(0, (n - k) / 2, s -> Binomial.binomial(n - s, s)));
  }
}
