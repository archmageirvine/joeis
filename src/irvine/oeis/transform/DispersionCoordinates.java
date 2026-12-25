package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.UnaryOperator;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.triangle.IteratedDispersion;

/**
 * Coordinates and inverse indices for an array whose rows iterate an increasing injection.
 * @author Gregory Morse
 */
public class DispersionCoordinates extends AbstractSequence {
  /** Desired coordinate or antidiagonal index. */
  public enum Output {
    /** Row index. */
    ROW,
    /** Column index. */
    COLUMN,
    /** Position on successive antidiagonals. */
    INVERSE,
    /** Position on successive antidiagonals after transposition. */
    TRANSPOSED_INVERSE
  }

  private final Sequence mSeeds;
  private final UnaryOperator<Z> mParent;
  private final Output mOutput;
  private final List<Z> mRoots = new ArrayList<>();
  private Z mN;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param seeds increasing positive row seeds
   * @param parent left inverse, with zero returned for a seed
   * @param output desired coordinate or antidiagonal index
   */
  protected DispersionCoordinates(final int offset, final Sequence seeds, final UnaryOperator<Z> parent, final Output output) {
    super(offset);
    mSeeds = seeds;
    mParent = parent;
    mOutput = output;
    mN = Z.valueOf(offset - 1L);
  }

  /**
   * Find the positive preimage in a strictly increasing sequence, or return zero if absent.
   * @param n value to invert
   * @param step increasing function with step(k) greater than k for positive k
   * @return positive preimage or zero
   */
  protected static Z preimage(final Z n, final UnaryOperator<Z> step) {
    Z lo = Z.ONE;
    Z hi = n;
    while (lo.compareTo(hi) < 0) {
      final Z mid = lo.add(hi).divide2();
      if (step.apply(mid).compareTo(n) < 0) {
        lo = mid.add(1);
      } else {
        hi = mid;
      }
    }
    return step.apply(lo).equals(n) ? lo : Z.ZERO;
  }

  /**
   * Undo the positive-index binary prefix-sum step if possible.
   * @param n positive integer
   * @return value before the step, or zero when absent
   */
  protected static Z binaryParent(final Z n) {
    return preimage(n, IteratedDispersion::binaryStep);
  }

  /**
   * Undo an ordinary factorial-base left shift if the value is in its image.
   * @param n positive integer
   * @return value before the shift, or zero when absent
   */
  protected static Z factorialParent(final Z n) {
    if (n.isOdd()) {
      return Z.ZERO;
    }
    final List<Z> digits = ZUtils.factorialBaseList(n);
    for (int k = 0; k < digits.size(); ++k) {
      if (digits.get(k).equals(Z.valueOf(digits.size() - k))) {
        return Z.ZERO;
      }
    }
    return FactorialBaseDigits.shiftRight(n, (d, p) -> d);
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.isZero()) {
      return Z.ZERO;
    }
    Z seed = mN;
    long depth = 1;
    Z parent;
    while (!(parent = mParent.apply(seed)).isZero()) {
      seed = parent;
      ++depth;
    }
    if (mOutput == Output.COLUMN) {
      return Z.valueOf(depth);
    }
    while (mRoots.isEmpty() || mRoots.get(mRoots.size() - 1).compareTo(seed) < 0) {
      mRoots.add(mSeeds.next());
    }
    final Z row = Z.valueOf(Collections.binarySearch(mRoots, seed) + 1L);
    if (mOutput == Output.ROW) {
      return row;
    }
    final Z t = row.add(depth - 2);
    return t.multiply(t.add(1)).divide2().add(mOutput == Output.INVERSE ? row : Z.valueOf(depth));
  }
}
