package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A213725 a(n)=0 if n is in the infinite trunk of Carl White's beanstalk (i.e., in A179016), otherwise 1 + number of steps to reach the farthest leaf in that finite branch of the beanstalk.
 * @author Gregory Morse
 */
public class A213725 extends Sequence0 {

  private final Sequence mTrunk = new A213719();
  private long mN = -1;

  protected Z combine(final Z left, final Z right) {
    return left.max(right).add(1);
  }

  private Z statistic(final long n) {
    // The two children, if present, are 2k and 2k+1 with the same parent.
    final long k = A213714.inverse(n);
    return k == 0 ? Z.ONE : combine(statistic(2 * k), statistic(2 * k + 1));
  }

  @Override
  public Z next() {
    ++mN;
    return mTrunk.next().isZero() ? statistic(mN) : Z.ZERO;
  }
}
