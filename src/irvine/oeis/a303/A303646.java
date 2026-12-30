package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000328;

/**
 * A303646 a(n) is the number of lattice points in a Cartesian grid between a square with integer sides 2*n and its inscribed circle. The sides of the square are parallel to the bisector of coordinate axes.
 * @author Gregory Morse
 */
public class A303646 extends Sequence1 {

  private final A000328 mDisk = new A000328();
  private long mN = 0;

  @Override
  public Z next() {
    final Z r = Z.valueOf(++mN).square().multiply2().sqrt();
    return r.multiply(r.add(1)).multiply2().add(1).subtract(mDisk.a(mN));
  }
}
