package irvine.oeis;

import java.util.Set;
import java.util.TreeSet;

import irvine.math.LongUtils;
import irvine.math.z.Z;

/**
 * Constructions of cyclic difference sets, listed in increasing order.
 * @author Gregory Morse
 */
public final class CyclicDifferenceSets {

  private CyclicDifferenceSets() { }

  /**
   * Nonzero power residues modulo a prime.
   * @param p prime
   * @param e exponent
   * @return the residues
   */
  public static Set<Z> residues(final int p, final int e) {
    final Set<Z> set = new TreeSet<>();
    for (int i = 1; i < p; ++i) {
      set.add(Z.valueOf(LongUtils.modPow(i, e, p)));
    }
    return set;
  }

  /**
   * Twin prime construction modulo p(p+2).
   * @param p smaller prime
   * @return the difference set
   */
  public static Set<Z> twinPrime(final int p) {
    final Set<Z> set = new TreeSet<>();
    final Z v = Z.valueOf(p * (p + 2));
    for (int i = 0; i < v.intValueExact(); ++i) {
      final Z x = Z.valueOf(i);
      if (i % (p + 2) == 0 || x.jacobi(v) == 1) {
        set.add(x);
      }
    }
    return set;
  }

  /**
   * Singer hyperplane in the projective space over GF(p^e).
   * @param p characteristic
   * @param e subfield degree
   * @param multiplier change of cyclic generator
   * @param shift translate selecting the desired representative
   * @param c primitive recurrence coefficients, oldest first
   * @return the difference set
   */
  public static Set<Z> singer(final int p, final int e, final int multiplier, final int shift, final int... c) {
    final int v = Math.toIntExact((LongUtils.pow(p, c.length) - 1) / (LongUtils.pow(p, e) - 1));
    // The recurrence gives a nonzero linear functional on powers of
    // a primitive element g. Since g^v generates the subfield, test the
    // functional on a basis of each projective point g^i GF(p^e).
    final int[] s = new int[e * v];
    s[c.length - 1] = 1;
    for (int i = c.length; i < s.length; ++i) {
      for (int j = 0; j < c.length; ++j) {
        s[i] += c[j] * s[i - c.length + j];
      }
      s[i] %= p;
    }
    final Set<Z> set = new TreeSet<>();
    for (int i = 0; i < v; ++i) {
      int j = i;
      while (j < s.length && s[j] == 0) {
        j += v;
      }
      if (j >= s.length) {
        set.add(Z.valueOf((multiplier * i + shift) % v));
      }
    }
    return set;
  }
}
