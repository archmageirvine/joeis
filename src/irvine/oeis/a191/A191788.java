package irvine.oeis.a191;

import irvine.oeis.base.DyckPathRunTriangle;

/**
 * A191788 Triangle read by rows: T(n,k) is the number of length n left factors of Dyck paths having k base pyramids. A base pyramid is a factor of the form U^j D^j (j&gt;0), starting at the horizontal axis.Here U=(1,1) and D=(1,-1).
 * @author Gregory Morse
 */
public class A191788 extends DyckPathRunTriangle {

  /** Construct the sequence. */
  public A191788() {
    super(Mode.PREFIX, Statistic.BASE_PYRAMIDS, n -> n / 2);
  }
}
