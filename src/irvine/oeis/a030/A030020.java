package irvine.oeis.a030;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A030020 Theta series of hypothetical extremal 16-dimensional strongly 6-modular lattice.
 * @author Gregory Morse
 */
public class A030020 extends Sequence0 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private static final Series<Q> E2 = new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return n == 0 ? Q.ONE : new Q(Functions.SIGMA1.z(n).multiply(-24));
    }
  };

  private final Series<Q> mTheta;
  private long mN = -1;

  private static Series<Q> twist(final Series<Q> f, final int p) {
    return RING.add(f, RING.multiply(RING.substitute(f, Math.abs(p)), new Q(p)));
  }

  private static Series<Q> hecke(final Series<Q> f, final int weight, final int t) {
    if (t == 1) {
      return f;
    }
    final Z scale = Z.valueOf(t).pow(weight - 1);
    return new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        final Q a = f.coeff(t * n);
        return n % t == 0 ? a.add(f.coeff(n / t).multiply(scale)) : a;
      }
    };
  }

  /**
   * Extremal forms of Scharlau and Schulze-Pillot, Section 4.
   * Each row (t,a,b,c) denotes T_t applied to A^a B^b C^c, where A, B, C
   * are the weight-two Eisenstein series with signs -+, +-, -- respectively.
   * @param p first prime
   * @param q second prime, or 1 for prime level
   * @param basis independent forms with the required Atkin-Lehner signs
   */
  protected A030020(final int p, final int q, final int[]... basis) {
    final Series<Q> a = q == 1 ? twist(E2, -p) : twist(twist(E2, -p), q);
    final Series<Q> b = twist(twist(E2, p), -q);
    final Series<Q> c = twist(twist(E2, -p), -q);
    final List<Series<Q>> forms = new ArrayList<>();
    for (final int[] row : basis) {
      final Series<Q> f = RING.multiply(RING.pow(a, row[1]), RING.pow(b, row[2]));
      forms.add(hecke(RING.multiply(f, RING.pow(c, row[3])), 2 * (row[1] + row[2] + row[3]), row[0]));
    }
    // Reduce the first d coefficients to the identity; the first form is 1 + O(x^d).
    for (int k = 0; k < forms.size(); ++k) {
      int pivot = k;
      while (forms.get(pivot).coeff(k).isZero()) {
        ++pivot;
      }
      Collections.swap(forms, k, pivot);
      final Series<Q> f = RING.divide(forms.get(k), forms.get(k).coeff(k));
      forms.set(k, f);
      for (int j = 0; j < forms.size(); ++j) {
        if (j != k) {
          final Series<Q> g = forms.get(j);
          forms.set(j, RING.subtract(g, RING.multiply(f, g.coeff(k))));
        }
      }
    }
    mTheta = forms.get(0);
  }

  /** Construct the sequence. */
  public A030020() {
    this(2, 3, new int[] {1, 3, 1, 0}, new int[] {1, 1, 3, 0});
  }

  @Override
  public Z next() {
    final Q term = mTheta.coeff(++mN);
    if (!term.isInteger()) {
      throw new ArithmeticException();
    }
    return term.num();
  }
}
