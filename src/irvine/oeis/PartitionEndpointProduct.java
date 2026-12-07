package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts partitions of length at least two by comparing their endpoint product with the total.
 * @author Gregory Morse
 */
public class PartitionEndpointProduct extends AbstractSequence {
  /** Relation of endpoint product to total. */
  public enum Relation {
    /** Product equal to the total. */
    EQUAL,
    /** Product at most the total. */
    AT_MOST,
    /** Product larger than the total. */
    LARGER
  }

  private final Relation mRelation;
  private Z[] mTerms = new Z[0];
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first integer to partition
   * @param relation comparison to the total
   */
  public PartitionEndpointProduct(final int offset, final Relation relation) {
    super(offset);
    mRelation = relation;
    mN = offset - 1;
  }

  private void extend() {
    final int size = Math.max(16, Math.multiplyExact(mTerms.length, 2));
    mTerms = new Z[size];
    Arrays.fill(mTerms, Z.ZERO);
    final Z[] inner = new Z[size];
    for (int small = 1; (long) small * small < size; ++small) {
      Arrays.fill(inner, Z.ZERO);
      inner[0] = Z.ONE;
      for (int large = small; large <= (size - 1) / small && large < size - small; ++large) {
        PartDivisorPartitions.addUnrestricted(inner, large);
        // Use the two endpoints once, including when both are equal.
        // All remaining parts are in the closed interval [small,large].
        final int shift = small + large;
        final int product = small * large;
        if (mRelation == Relation.EQUAL) {
          if (product >= shift) {
            mTerms[product] = mTerms[product].add(inner[product - shift]);
          }
        } else {
          for (int n = Math.max(product, shift); n < size; ++n) {
            mTerms[n] = mTerms[n].add(inner[n - shift]);
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mTerms.length) {
      extend();
    }
    if (mRelation == Relation.LARGER && mN > 0) {
      return Functions.PARTITIONS.z(mN).subtract(1).subtract(mTerms[mN]);
    }
    return mTerms[mN];
  }
}
