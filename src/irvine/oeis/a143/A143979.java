package irvine.oeis.a143;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A143979 Rectangular array R by antidiagonals: label each unit square in the first quadrant lattice by its northeast vertex (x,y) and mark squares having |x-y| = 0 (mod 3); then R(m,n) is the number of UNmarked squares in the rectangle [0,m] X [0,n].
 * @author Gregory Morse
 */
public class A143979 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A143979() {
    super(1, 1, 1, 1, (i, j) -> Z.valueOf(i).multiply(j).subtract(new Q(Z.valueOf(i).multiply(j), 3).ceiling()));
  }
}
