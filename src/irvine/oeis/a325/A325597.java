package irvine.oeis.a325;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A325597 a(n) is the least number not 2a(m) + a(m-1) for any m &lt; n.
 * @author Gregory Morse
 */
public class A325597 extends Sequence1 {

  private final Queue<Z> mExcluded = new ArrayDeque<>();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    final Z prev = mN;
    mN = mN.add(1);
    if (mN.equals(mExcluded.peek())) {
      mExcluded.remove();
      mN = mN.add(1);
    }
    // Successive excluded values differ by at least three.
    if (!prev.isZero()) {
      mExcluded.add(mN.multiply2().add(prev));
    }
    return mN;
  }
}
