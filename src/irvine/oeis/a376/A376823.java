package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.a179.A179043;
import irvine.oeis.a184.A184278;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A376823 Number of colorings of a toroidal n X n grid using exactly three colors under translational symmetry.
 * @author Gregory Morse
 */
public class A376823 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A376823() {
    super(1, (self, n) -> self.s(0).subtract(Z.valueOf(3).multiply(self.s(1))).add(3), "", new A184278(), new A179043());
  }
}
