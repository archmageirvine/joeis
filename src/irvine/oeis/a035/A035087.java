package irvine.oeis.a035;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.gf.EgfSequence;

/**
 * A035087 Number of labeled rooted polygonal cacti (Husimi graphs) with n nodes.
 * @author Sean A. Irvine
 */
public class A035087 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A035087(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A035087() {
    super(1);
  }

  private final EgfSequence mSeq = new EgfSequence(1, "reversion(x*exp(-x^2/(2*(1-x))))");
  protected int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return mSeq.next();
  }
}
