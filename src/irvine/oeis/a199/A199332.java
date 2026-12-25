package irvine.oeis.a199;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A199332 Triangle read by rows, where even numbered rows contain the nonsquares (cf. A000037) and odd rows contain replicated squares.
 * @author Gregory Morse
 */
public class A199332 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A199332() {
    super(1, 1, 1, (n, k) -> (Z.valueOf(n).isOdd() ? new Q(Z.valueOf(n).add(1).pow(2), 4) : new Q(Z.valueOf(n).pow(2), 4).add(k)).toZ());
  }
}
