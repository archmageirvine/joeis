package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A144000 Rectangular array by antidiagonals: label each unit square in the first quadrant lattice by its northeast vertex (x,y) and mark squares for which x + y == 0 (mod 3); then R(m,n) is the number of marked squares in the rectangle [0,m]x[0,n].
 * @author Gregory Morse
 */
public class A144000 extends LambdaArray {

  /** Construct the sequence. */
  public A144000() {
    super(1, 1, 1, 1, (m, n) -> Z.valueOf((2L * m * n + (n % 3 == 1 ? 1 : 0)) / 3));
  }
}
