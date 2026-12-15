package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Complex irreducible character degrees of PSL and PSU, with multiplicities.
 * Green's partition parametrization and its unitary analogue use Frobenius
 * orbits for q and -q respectively. Restrict to the special group by
 * Clifford theory, retaining characters trivial on its center.
 * @author Gregory Morse
 */
public class ProjectiveCharacterDegrees extends FiniteSequence {

  private static final class Orbit {
    private final int mLength;
    private final int mExponent;
    private int mTwist;

    private Orbit(final int length, final int exponent) {
      mLength = length;
      mExponent = exponent;
    }
  }

  private static final class Degrees {
    private final List<Orbit> mOrbits = new ArrayList<>();
    private final List<Z> mDegrees = new ArrayList<>();
    private final int mOrder;
    private final int mCenter;
    private final int[] mLabels;
    private final Z[] mFactors;
    private final Z mQ;

    private Degrees(final int n, final int q) {
      mQ = Z.valueOf(Math.abs(q));
      mOrder = Math.abs(q - 1);
      mCenter = Functions.GCD.i(n, mOrder);
      mFactors = new Z[n + 1];
      Z product = Z.ONE;
      for (int d = 1; d <= n; ++d) {
        final Z power = Z.valueOf(q).pow(d).subtract(1);
        mFactors[d] = power.abs();
        product = product.multiply(mFactors[d]);
        orbits(q, d, power.intValueExact());
      }
      mLabels = new int[mOrbits.size()];
      search(0, n, 0, product, Z.ONE);
      Collections.sort(mDegrees);
    }

    // Exponent e denotes e/(q^d-1) modulo 1. Its norm has exponent e
    // modulo |q-1|. Multiplication by a central scalar shifts the exponent.
    private void orbits(final int q, final int d, final int power) {
      final int mod = Math.abs(power);
      final int[] index = new int[mod];
      Arrays.fill(index, -1);
      final int first = mOrbits.size();
      for (int e = 0; e < mod; ++e) {
        if (index[e] == -1) {
          int x = e;
          int size = 0;
          do {
            index[x] = mOrbits.size();
            x = Math.floorMod((long) x * q, mod);
            ++size;
          } while (x != e);
          if (size == d) {
            mOrbits.add(new Orbit(d, e));
          }
        }
      }
      for (int k = first; k < mOrbits.size(); ++k) {
        final Orbit orbit = mOrbits.get(k);
        orbit.mTwist = index[Math.floorMod(orbit.mExponent + power / mCenter, mod)];
      }
    }

    // Trivial central restriction means that the determinant is an n-th
    // power. Normalize it to one, leaving the n-th roots of unity as twists.
    private void emit(final Z numerator, final Z denominator) {
      final int[] image = mCenter > 1 ? mLabels.clone() : mLabels;
      int stabilizer = 1;
      for (int t = 1; t < mCenter; ++t) {
        final int[] copy = image.clone();
        for (int i = 0; i < image.length; ++i) {
          image[mOrbits.get(i).mTwist] = copy[i];
        }
        final int cmp = Arrays.compare(image, mLabels);
        if (cmp < 0) {
          return;
        }
        if (cmp == 0) {
          ++stabilizer;
        }
      }
      // A cyclic stabilizer of order s gives s constituents of degree D/s.
      final Z degree = numerator.divide(denominator.multiply(stabilizer));
      for (int k = 0; k < stabilizer; ++k) {
        mDegrees.add(degree);
      }
    }

    private void search(final int start, final int left, final int det, final Z numerator, final Z denominator) {
      if (left == 0) {
        if (det % mOrder == 0) {
          emit(numerator, denominator);
        }
        return;
      }
      for (int i = start; i < mOrbits.size(); ++i) {
        final Orbit orbit = mOrbits.get(i);
        final int d = orbit.mLength;
        if (d > left) {
          break;
        }
        int label = 0;
        for (int m = 1; m * d <= left; ++m) {
          final IntegerPartition partitions = new IntegerPartition(m);
          int[] p;
          while ((p = partitions.next()) != null) {
            mLabels[i] = ++label;
            final int[] dual = IntegerPartition.dual(p);
            int exponent = 0;
            Z hooks = denominator;
            for (int r = 0; r < p.length; ++r) {
              exponent += r * p[r];
              for (int c = 0; c < p[r]; ++c) {
                final int hook = p[r] - c + dual[c] - r - 1;
                hooks = hooks.multiply(mFactors[d * hook]);
              }
            }
            search(i + 1, left - m * d, det + m * orbit.mExponent, numerator.multiply(mQ.pow(d * exponent)), hooks);
          }
        }
        mLabels[i] = 0;
      }
    }
  }

  /**
   * Construct the degree sequence.
   * @param n dimension
   * @param q field size parameter
   * @param unitary true for PSU, false for PSL
   */
  public ProjectiveCharacterDegrees(final int n, final int q, final boolean unitary) {
    super(1, FINITE, new Degrees(n, unitary ? -q : q).mDegrees);
  }
}
