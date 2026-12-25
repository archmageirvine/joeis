package irvine.oeis.a191;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A191928 Array read by antidiagonals: T(m,n) = floor(m/2)*floor((m-1)/2)*floor(n/2)*floor((n-1)/2).
 * @author Gregory Morse
 */
public class A191928 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A191928() {
    super(0, 0, 0, 1, (m, n) -> new Q(m, 2).floor().multiply(new Q(Z.valueOf(m).subtract(1), 2).floor()).multiply(new Q(n, 2).floor()).multiply(new Q(Z.valueOf(n).subtract(1), 2).floor()));
  }
}
