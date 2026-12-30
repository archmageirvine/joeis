package irvine.oeis.a048;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000219;
import irvine.oeis.a096.A096419;

/**
 * A048139 Number of planar partitions of n, when partitions that are rotations of each other (when regarded as 3-D objects) are counted only once.
 * @author Gregory Morse
 */
public class A048139 extends A096419 {

  private final Sequence mAll = new A000219().skip();

  @Override
  public Z next() {
    // Both nonidentity rotations fix precisely the cyclically symmetric partitions.
    return mAll.next().add(super.next().multiply2()).divide(3);
  }
}
