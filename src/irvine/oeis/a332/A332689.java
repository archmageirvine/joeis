package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.InradiusTriangles;
import irvine.oeis.Sequence1;

/**
 * A332689 Number of distinct areas of integer-sided triangles whose area equals n times their perimeter.
 * @author Gregory Morse
 */
public class A332689 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return Z.valueOf(InradiusTriangles.areas(++mN).size());
  }
}
