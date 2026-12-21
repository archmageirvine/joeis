package irvine.oeis.transform;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * Label the isomorphism types of the unit groups for a sequence of moduli.
 * @author Gregory Morse
 */
public class UnitGroupLabels extends AbstractSequence {

  private final Map<List<Z>, Z> mLabels = new HashMap<>();
  private final Sequence mModuli;
  private final boolean mOrdinal;

  /**
   * Construct the transform.
   * @param offset sequence offset
   * @param moduli sequence of positive moduli
   * @param ordinal count occurrences instead of assigning first-appearance labels
   */
  public UnitGroupLabels(final int offset, final Sequence moduli, final boolean ordinal) {
    super(offset);
    mModuli = moduli;
    mOrdinal = ordinal;
  }

  @Override
  public Z next() {
    // These are precisely the exponents in A289625, in reverse order.
    final List<Z> key = UnitGroup.invariantFactors(mModuli.next());
    return mOrdinal ? mLabels.merge(key, Z.ONE, Z::add) : mLabels.computeIfAbsent(key, k -> Z.valueOf(mLabels.size() + 1));
  }
}
