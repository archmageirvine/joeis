package irvine.math.group;

import java.util.Arrays;
import java.util.function.LongConsumer;
import java.util.function.LongPredicate;

import irvine.factor.factor.Jaguar;
import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Primitive roots of a positive modulus.
 * @author Gregory Morse
 */
public final class PrimitiveRoots {

  private final long mModulus;
  private final long mGenerator;
  private final long mPhi;
  private long[] mFactors;

  /**
   * Prepare the multiplicative group.
   * @param modulus the modulus
   */
  public PrimitiveRoots(final long modulus) {
    mModulus = modulus;
    mGenerator = modulus < 2 ? 0 : Functions.LEAST_PRIMITIVE_ROOT.l(modulus);
    mPhi = mGenerator == 0 ? 0 : Functions.PHI.l(modulus);
  }

  private long[] factors() {
    if (mFactors == null) {
      mFactors = Arrays.stream(Jaguar.factor(mPhi).toZArray()).mapToLong(Z::longValueExact).toArray();
    }
    return mFactors;
  }

  /**
   * Count the primitive roots.
   * @return the number of roots
   */
  public long count() {
    if (mPhi == 0) {
      return 0;
    }
    long count = mPhi;
    for (final long p : factors()) {
      count -= count / p;
    }
    return count;
  }

  /**
   * Count the roots satisfying a condition.
   * @param predicate a condition on each root
   * @return the number of selected roots
   */
  public long count(final LongPredicate predicate) {
    final long[] result = {0};
    forEach(r -> {
      if (predicate.test(r)) {
        ++result[0];
      }
    });
    return result[0];
  }

  /**
   * Return the least matching positive representative, or zero.
   * @param predicate a condition on each root
   * @return the least selected root
   */
  public long least(final LongPredicate predicate) {
    if (mPhi != 0) {
      for (long r = mGenerator; r < mModulus; ++r) {
        if (predicate.test(r) && contains(r)) {
          return r;
        }
      }
    }
    return 0;
  }

  /**
   * Return the greatest matching positive representative, or zero.
   * @param predicate a condition on each root
   * @return the greatest selected root
   */
  public long greatest(final LongPredicate predicate) {
    if (mPhi != 0) {
      for (long r = mModulus - 1; r >= mGenerator; --r) {
        if (predicate.test(r) && contains(r)) {
          return r;
        }
      }
    }
    return 0;
  }

  /**
   * Sum the powers of the positive representatives.
   * @param exponent a nonnegative exponent
   * @return the power sum
   */
  public Z sum(final int exponent) {
    if (exponent == 1 && mModulus <= Integer.MAX_VALUE) {
      final long[] result = {0};
      forEach(r -> result[0] += r);
      return Z.valueOf(result[0]);
    }
    final Z[] result = {Z.ZERO};
    forEach(r -> result[0] = result[0].add(Z.valueOf(r).pow(exponent)));
    return result[0];
  }

  /**
   * Multiply the positive representatives.
   * @return the product
   */
  public Z product() {
    final Z[] result = {Z.ONE};
    forEach(r -> result[0] = result[0].multiply(r));
    return result[0];
  }

  /**
   * Find the longest interval between successive roots around the residue circle.
   * @return the maximum gap, or zero if there is no root
   */
  public long maxGap() {
    final long[] list = sorted(r -> true);
    if (list.length == 0) {
      return 0;
    }
    long gap = mModulus - list[list.length - 1] + list[0];
    for (int k = 1; k < list.length; ++k) {
      gap = Math.max(gap, list[k] - list[k - 1]);
    }
    return gap;
  }

  /**
   * Test a representative between 1 and the modulus minus one.
   * @param r the representative
   * @return whether the representative is a primitive root
   */
  public boolean contains(final long r) {
    if (mPhi == 0 || r < 1 || r >= mModulus || Functions.GCD.l(r, mModulus) != 1) {
      return false;
    }
    for (final long p : factors()) {
      if (LongUtils.modPow(r, mPhi / p, mModulus) == 1) {
        return false;
      }
    }
    return true;
  }

  /**
   * Enumerate the powers of a generator with exponents coprime to its order.
   * @param consumer consumer of the roots
   */
  public void forEach(final LongConsumer consumer) {
    if (mPhi == 0) {
      return;
    }
    final boolean[] composite;
    if (mPhi <= 1 << 20) {
      composite = new boolean[(int) mPhi + 1];
      for (final long p : factors()) {
        for (int k = (int) p; k < composite.length; k += (int) p) {
          composite[k] = true;
        }
      }
    } else {
      composite = null;
    }
    final boolean fits = Long.MAX_VALUE / mGenerator >= mModulus - 1;
    long r = mGenerator;
    for (long k = 1; k <= mPhi; ++k) {
      if (composite == null ? Functions.GCD.l(k, mPhi) == 1 : !composite[(int) k]) {
        consumer.accept(r);
      }
      r = fits ? r * mGenerator % mModulus : Z.valueOf(r).multiply(mGenerator).mod(mModulus);
    }
  }

  /**
   * Select the roots satisfying the predicate, in increasing order.
   * @param predicate a condition on each root
   * @return the selected roots
   */
  public long[] sorted(final LongPredicate predicate) {
    final long[] roots = new long[Math.toIntExact(count())];
    final int[] size = {0};
    forEach(r -> {
      if (predicate.test(r)) {
        roots[size[0]++] = r;
      }
    });
    final long[] result = Arrays.copyOf(roots, size[0]);
    Arrays.sort(result);
    return result;
  }
}
