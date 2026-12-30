package irvine.oeis.a256;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a166.A166133;

/**
 * A256561 Indices of primes in A166133.
 * @author Gregory Morse
 */
public class A256561 extends Sequence1 {

  private final A166133 mSeq = new A166133();
  private final Sequence mTargets;
  private final Map<Z, Long> mPositions = new HashMap<>();
  private long mN = 0;

  /** Construct the sequence. */
  public A256561() {
    this(new A000040());
  }

  protected A256561(final Sequence targets) {
    mTargets = targets;
  }

  @Override
  public Z next() {
    final Z target = mTargets.next();
    // Search in target order, not in order of appearance in A166133.
    while (!mPositions.containsKey(target)) {
      final Z t = mSeq.next();
      ++mN;
      if (t.compareTo(target) >= 0) {
        mPositions.put(t, mN);
      }
    }
    return Z.valueOf(mPositions.remove(target));
  }
}
