package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiPredicate;

import irvine.math.z.Z;

/**
 * Ranks in standard order of compositions with restrictions on maximal runs.
 * @author Gregory Morse
 */
public class RestrictedRunRanks extends AbstractSequence {

  private final BiPredicate<Integer, Integer> mAllowed;
  private int mWeight = 0;
  private Iterator<Z> mRanks = Collections.singleton(Z.ZERO).iterator();

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param allowed test on the run length and the part being repeated
   */
  protected RestrictedRunRanks(final int offset, final BiPredicate<Integer, Integer> allowed) {
    super(offset);
    mAllowed = allowed;
  }

  private void generate(final List<Z> ranks, final Z rank, final int remaining, final int previous) {
    if (remaining == 0) {
      ranks.add(rank);
      return;
    }
    for (int part = 1; part <= remaining; ++part) {
      if (part != previous) {
        Z next = rank;
        for (int len = 1; len <= remaining / part; ++len) {
          next = next.multiply2().add(1).shiftLeft(part - 1);
          if (mAllowed.test(len, part)) {
            generate(ranks, next, remaining - len * part, part);
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    while (!mRanks.hasNext()) {
      final List<Z> ranks = new ArrayList<>();
      generate(ranks, Z.ZERO, ++mWeight, 0);
      Collections.sort(ranks);
      mRanks = ranks.iterator();
    }
    return mRanks.next();
  }
}
