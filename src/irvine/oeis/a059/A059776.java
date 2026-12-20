package irvine.oeis.a059;

import irvine.math.z.Z;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EtaProductSequence;

/**
 * A059776 Three-quadrant Ferrers graphs that partition n.
 * @author Sean A. Irvine
 */
public class A059776 extends ConvolutionSequence {

  private static final class Signs extends Sequence0 {
    private long mN = -1;
    private long mNext = 1;
    private long mLength = 1;

    @Override
    public Z next() {
      if (++mN == mNext) {
        mNext += ++mLength;
      }
      return (mLength & 1) == 1 ? Z.ONE : Z.NEG_ONE;
    }
  }

  /** Construct the sequence. */
  public A059776() {
    super(0, new Signs(), new EtaProductSequence(0, "[1,-3]"));
  }
}
