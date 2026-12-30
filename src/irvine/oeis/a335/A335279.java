package irvine.oeis.a335;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a124.A124771;

/**
 * A335279 Positions of first appearances in A124771 = number of distinct contiguous subsequences of compositions in standard order.
 * @author Gregory Morse
 */
public class A335279 extends Sequence1 {

  private final A124771 mSeq = new A124771();
  private final HashSet<Z> mSeen = new HashSet<>();
  private long mN = -1;

  @Override
  public Z next() {
    do {
      ++mN;
    } while (!mSeen.add(mSeq.next()));
    return Z.valueOf(mN);
  }
}
