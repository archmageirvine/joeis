package irvine.oeis.cons;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * An infinite radical with successive maps (a(k) + b(k) x)^(1/d(k)).
 * @author Gregory Morse
 */
public final class NestedRadical extends CR {

  private final IntFunction<CR> mA;
  private final IntFunction<Z> mB;
  private final IntUnaryOperator mDegree;
  private final IntFunction<Z> mUpper;

  /**
   * Construct a nested radical. Indices start at 1. The supplied upper
   * bounds U must satisfy U(k)^d(k) &gt;= a(k) + b(k) U(k+1).
   * For convergence, log(U(k)) must be o(2^k); a(k) is at least 1,
   * b(k) is positive, and d(k) is at least 2.
   * @param a additive coefficients
   * @param b multiplicative coefficients
   * @param degree root degrees
   * @param upper upper bound on the radical starting at the given level
   */
  public NestedRadical(final IntFunction<CR> a, final IntFunction<Z> b, final IntUnaryOperator degree, final IntFunction<Z> upper) {
    mA = a;
    mB = b;
    mDegree = degree;
    mUpper = upper;
  }

  /**
   * Construct a nested square root with a(k) bounded by 16^(k+2)/2.
   * @param a additive coefficients
   */
  public NestedRadical(final IntFunction<CR> a) {
    this(a, k -> Z.ONE, k -> 2, k -> Z.ONE.shiftLeft(2 * (k + 2)));
  }

  private static IntFunction<CR> coefficients(final Sequence sequence) {
    final List<CR> terms = new ArrayList<>();
    return k -> {
      while (terms.size() < k) {
        terms.add(CR.valueOf(sequence.next()));
      }
      return terms.get(k - 1);
    };
  }

  /**
   * Construct a nested square root of the terms of a sequence.
   * @param sequence additive coefficients, bounded by 16^(k+2)/2
   */
  public NestedRadical(final Sequence sequence) {
    this(coefficients(sequence));
  }

  private static BigInteger root(final BigInteger n, final int degree) {
    if (degree == 2) {
      return n.sqrt();
    }
    // A floating estimate only seeds Newton iteration. An exact power
    // comparison establishes the upper bound before starting.
    final int shift = Math.max(0, n.bitLength() - 48);
    final double head = n.shiftRight(shift).longValueExact() + 1.0;
    final double estimate = Math.exp((Math.log(head) + (shift % degree) * Math.log(2)) / degree);
    final long seed = (long) Math.ceil(estimate * (1L << 45)) + 1;
    BigInteger r = BigInteger.valueOf(seed).shiftLeft(shift / degree - 45).add(BigInteger.ONE);
    while (r.pow(degree).compareTo(n) < 0) {
      r = r.shiftLeft(1);
    }
    final BigInteger d = BigInteger.valueOf(degree);
    final BigInteger d1 = BigInteger.valueOf(degree - 1);
    while (true) {
      final BigInteger t = r.multiply(d1).add(n.divide(r.pow(degree - 1))).divide(d);
      if (t.compareTo(r) >= 0) {
        return r;
      }
      r = t;
    }
  }

  @Override
  protected Z approximate(final int precision) {
    for (int depth = 16, extra = 20; ; depth = Math.multiplyExact(depth, 2), extra += 2) {
      final int bits = Math.max(32, extra - precision);
      final int[] schedule = new int[depth + 1];
      final int[] degree = new int[depth];
      final CR[] a = new CR[depth];
      final Z[] b = new Z[depth];
      schedule[0] = bits;
      for (int j = 0; j < depth; ++j) {
        a[j] = mA.apply(j + 1);
        b[j] = mB.apply(j + 1);
        degree[j] = mDegree.applyAsInt(j + 1);
        // For b = 1, an upper bound on the derivative gives a safe
        // reduction in precision. The interval below checks all rounding.
        final int exponent = a[j].getApprox(0).subtract(1).max(Z.ONE).bitLength() - 1;
        final int reduction = (31 - Integer.numberOfLeadingZeros(degree[j]))
          + (int) ((long) (degree[j] - 1) * exponent / degree[j]);
        schedule[j + 1] = Math.max(16, schedule[j] - (b[j].isOne() ? reduction : 0));
      }
      BigInteger lo = BigInteger.ONE.shiftLeft(schedule[depth]);
      BigInteger hi = mUpper.apply(depth + 1).bigIntegerValue().shiftLeft(schedule[depth]);
      for (int j = depth - 1; j >= 0; --j) {
        final int p = schedule[j];
        final int lift = p - schedule[j + 1];
        final BigInteger value = a[j].getApprox(-p).bigIntegerValue();
        final BigInteger mult = b[j].bigIntegerValue();
        final int shift = Math.multiplyExact(p, degree[j] - 1);
        final BigInteger lowRadicand = value.subtract(BigInteger.ONE).add(lo.shiftLeft(lift).multiply(mult)).shiftLeft(shift);
        final BigInteger highRadicand = value.add(BigInteger.ONE).add(hi.shiftLeft(lift).multiply(mult)).shiftLeft(shift);
        final BigInteger lower = root(lowRadicand, degree[j]);
        final BigInteger upper = lower.add(BigInteger.ONE);
        hi = upper.pow(degree[j]).compareTo(highRadicand) >= 0
          ? upper : root(highRadicand, degree[j]).add(BigInteger.ONE);
        lo = lower.max(BigInteger.ONE.shiftLeft(p));
      }
      // In logarithmic coordinates each map contracts by at least 1/2.
      // The unrounded tail interval therefore shrinks with increasing depth.
      final int scale = Math.addExact(bits, precision);
      if (hi.subtract(lo).bitLength() < scale) {
        return CR.scale(Z.valueOf(lo.add(hi)), -scale - 1);
      }
    }
  }
}
