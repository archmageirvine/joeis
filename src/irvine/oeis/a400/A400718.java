package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.UnionSequence;

/**
 * A400718 Numbers of the form m*t^5, where m is 8, 9, or 42 and t is a positive integer not divisible by 5.
 * @author Sean A. Irvine
 */
public class A400718 extends UnionSequence {

  private static final class MySequence extends Sequence1 {
    private final long mM;
    private long mN = 0;
    private MySequence(final long m) {
      mM = m;
    }

    @Override
    public Z next() {
      if (++mN % 5 == 0) {
        ++mN;
      }
      return Z.valueOf(mN).pow(5).multiply(mM);
    }
  }

  /** Construct the sequence. */
  public A400718() {
    super(1, new MySequence(8), new MySequence(9), new MySequence(42));
  }
}
