package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.transform.EtaProductSequence;

/**
 * A001934 Expansion of 1/theta_4(q)^2 in powers of q.
 * @author Sean A. Irvine
 */
public class A001934 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A001934(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A001934() {
    super(0);
  }

  private final EtaProductSequence mEta = new EtaProductSequence(0, "[1,-4;2,2]");

  @Override
  public Z next() {
    return mEta.next();
  }
}
