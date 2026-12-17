package irvine.oeis.a221;

import irvine.math.z.Z;
import irvine.oeis.GridOccupancyArray;

/**
 * A221314 T(n,k)=Square root of number of nXk arrays of occupancy after each element moves to some horizontal or vertical neighbor, with every occupancy equal to zero or two.
 * @author Gregory Morse
 */
public class A221314 extends GridOccupancyArray {

  /** Construct the sequence. */
  public A221314() {
    super(ORTHOGONAL, 2, true);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return super.matrixElement(n, k).sqrt();
  }
}
