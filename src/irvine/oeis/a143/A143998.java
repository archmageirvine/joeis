package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A143998 Rectangular array by antidiagonals: label each unit square in the first quadrant lattice by its northeast vertex (x,y) and mark squares for which (x,y) is congruent mod 4 to one of the following: (1,1), (2,3), (3,2), (4,0); then R(m,n) is the number of marked squares in the rectangle [0,m]x[0,n].
 * @author Gregory Morse
 */
public class A143998 extends LambdaArray {

  /** Construct the sequence. */
  public A143998() {
    super(1, 1, 1, 1, (m, n) -> Z.valueOf(m * (long) n - (m * (long) n + 3) / 4));
  }
}
