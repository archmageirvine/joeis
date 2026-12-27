package irvine.oeis.a288;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A288774 a(n) is the largest positive integers whose partitions into consecutive parts can be totally represented in the first n rows of the table described in A286000.
 * @author Gregory Morse
 */
public class A288774 extends Sequence1 {

  private final List<Z> mEnds = new ArrayList<>();
  private final Sequence mEndSequence = new A288529();

  @Override
  public Z next() {
    mEnds.add(mEndSequence.next());
    int k = mEnds.size();
    while (mEnds.get(k - 1).compareTo(mEnds.size()) > 0) {
      --k;
    }
    return Z.valueOf(k);
  }
}
