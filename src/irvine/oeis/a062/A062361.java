package irvine.oeis.a062;

import irvine.math.z.Z;
import irvine.oeis.RegularPolygonRegions;
import irvine.oeis.Sequence3;

/**
 * A062361 Number of triangular regions in regular n-gon with all diagonals drawn.
 * @author Gregory Morse
 */
public class A062361 extends Sequence3 {

  private int mN = 2;

  @Override
  public Z next() {
    return RegularPolygonRegions.count(++mN, 3);
  }
}
