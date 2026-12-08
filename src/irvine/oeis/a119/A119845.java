package irvine.oeis.a119;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A119845 Positions where new distinct values appear in A119842.
 * @author Gregory Morse
 */
public class A119845 extends Sequence1 {
  private final Set<Z> mSeen = new HashSet<>();
  private final A119842 mSeq = new A119842();
  private long mN = 0;

  @Override
  public Z next() {
    do {
      ++mN;
    } while (!mSeen.add(mSeq.next()));
    return Z.valueOf(mN);
  }
}
