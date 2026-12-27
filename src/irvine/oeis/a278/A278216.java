package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a255.A255131;

/**
 * A278216 Number of children that node n has in the tree defined by the edge relation A255131(child) = parent, "the least squares beanstalk".
 * @author Gregory Morse
 */
public class A278216 extends Sequence0 {

  private final DirectSequence mParent = DirectSequence.create(0, new A255131());
  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    // Include the root's self-preimage, as in the defining sum.
    int count = 0;
    for (long k = mN; k <= mN + 4; ++k) {
      if (mParent.a(k).longValueExact() == mN) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
