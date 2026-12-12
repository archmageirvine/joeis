package irvine.oeis.a294;

import irvine.math.function.Functions;
import irvine.math.group.UnitGroup;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.UnionSequence;
import irvine.oeis.a002.A002110;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A294342 Numbers k at which the ratio (number of squares in the multiplicative group modulo k)/k reaches a new minimum.
 * @author Gregory Morse
 */
public class A294342 extends Sequence1 {

  private final Sequence mCandidates = new UnionSequence(1, stream(0), stream(1), stream(2), stream(3));
  private Q mRecord = Q.TWO;

  private static Sequence stream(final int twos) {
    return new SimpleTransformSequence(new A002110().skip(1), n -> n.shiftLeft(twos - 1));
  }

  @Override
  public Z next() {
    while (true) {
      final Z n = mCandidates.next();
      final Q density = new Q(Functions.PHI.z(n), n.shiftLeft(UnitGroup.invariantFactors(n).size()));
      if (density.compareTo(mRecord) < 0) {
        mRecord = density;
        return n;
      }
    }
  }
}
