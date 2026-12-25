package irvine.oeis.a143;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A143976 Rectangular array R by antidiagonals: label each unit square in the first quadrant lattice by its northeast vertex (x,y) and mark squares having x + y == 1 (mod 3); then R(m,n) is the number of UNmarked squares in the rectangle [0,m] X [0,n].
 * @author Gregory Morse
 */
public class A143976 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A143976() {
    super(1, 1, 1, 1, (m, n) -> Z.valueOf(m).multiply(n).subtract(new Q(Z.valueOf(m).multiply(n), 3).floor()));
  }
}
