package irvine.oeis.transform;

import java.util.function.UnaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.PrimeShiftFactors;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * An integer permutation specified by an exact prime-shift map.
 * @author Gregory Morse
 */
public class PrimeShiftPermutation extends Sequence1 implements DirectSequence {

  private final UnaryOperator<Z> mMap;
  private Z mN = Z.ZERO;

  /**
   * Construct the permutation.
   * @param map the permutation on positive integers
   */
  protected PrimeShiftPermutation(final UnaryOperator<Z> map) {
    mMap = map;
  }

  /**
   * Construct the composition of two permutations.
   * @param first permutation applied first
   * @param second permutation applied second
   */
  protected PrimeShiftPermutation(final DirectSequence first, final DirectSequence second) {
    this(n -> second.a(first.a(n)));
  }

  /**
   * Construct the prime-order permutation.
   * @param shifter alternating prime order
   * @param inverse whether to convert back to the ordinary order
   */
  protected PrimeShiftPermutation(final PrimeShiftFactors shifter, final boolean inverse) {
    this(n -> shifter.reorder(Jaguar.factor(n), inverse).product());
  }

  @Override
  public Z a(final Z n) {
    return mMap.apply(n);
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return a(mN);
  }
}
