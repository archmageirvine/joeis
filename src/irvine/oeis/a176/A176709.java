package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.a160.A160449;

/**
 * A176709 Number of isomorphism classes of 6-fold coverings of a connected graph with Betti number n.
 * @author Gregory Morse
 */
public class A176709 extends A160449 {

  /** Construct the sequence. */
  public A176709() {
    super(0);
  }

  private int mN = -1;

  @Override
  public Z next() {
    return t(6, ++mN);
  }
}
