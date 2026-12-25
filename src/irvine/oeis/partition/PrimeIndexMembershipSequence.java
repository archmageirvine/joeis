package irvine.oeis.partition;

import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.PrimeIndexPartition;
import irvine.math.partition.PrimeIndexPartition.Relation;
import irvine.math.partition.PrimeIndexProfiles;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Greedy membership tests on prime indices smaller than the candidate.
 * @author Gregory Morse
 */
public class PrimeIndexMembershipSequence extends Sequence1 {

  /** Membership conditions. */
  public enum Mode {
    /** All parts belong, and the indices and multiplicities each have gcd one. */
    RELATIVELY_PRIME,
    /** All parts belong and the parts are pairwise coprime. */
    PAIRWISE,
    /** At most one part belongs. */
    AT_MOST_ONE,
    /** Exactly one part belongs, after the initial one. */
    ONE
  }

  private final Set<Z> mMembers = new HashSet<>();
  private final Mode mMode;
  private Z mN = Z.ZERO;

  /**
   * Construct the membership sequence.
   * @param mode rule on the indices of a candidate
   */
  protected PrimeIndexMembershipSequence(final Mode mode) {
    mMode = mode;
  }

  private boolean accepts(final Z n) {
    if (n.isOne()) {
      return true;
    }
    final Z[] parts = PrimeIndexProfiles.parts(n);
    int count = 0;
    for (final Z z : parts) {
      if (mMembers.contains(z)) {
        ++count;
      }
    }
    switch (mMode) {
      case AT_MOST_ONE:
        return count <= 1;
      case ONE:
        return count == 1;
      case PAIRWISE:
        return count == parts.length && new PrimeIndexPartition(n).pairs(Relation.COPRIME, false, false);
      default:
        if (count != parts.length) {
          return false;
        }
        final PrimeIndexPartition p = new PrimeIndexPartition(n);
        return p.gcd(0).isOne() && p.multiplicityGcd() == 1;
    }
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (!accepts(mN));
    mMembers.add(mN);
    return mN;
  }
}
