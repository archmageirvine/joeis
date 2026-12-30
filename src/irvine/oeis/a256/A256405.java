package irvine.oeis.a256;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a166.A166133;

/**
 * A256405 a(n) = smallest missing number after seeing A166133(n).
 * @author Gregory Morse
 */
public class A256405 extends Sequence1 {

  private final A166133 mSeq = new A166133();
  private final Set<Z> mSeen = new HashSet<>();
  private Z mMex = Z.ONE;

  @Override
  public Z next() {
    mSeen.add(mSeq.next());
    while (mSeen.remove(mMex)) {
      mMex = mMex.add(1);
    }
    return mMex;
  }
}
