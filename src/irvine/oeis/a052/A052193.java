package irvine.oeis.a052;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;
import irvine.util.string.English;

/**
 * A052193 Positive integers sorted by length of name in American English and alphabetical order.
 * @author Gregory Morse
 */
public class A052193 extends AbstractSequence implements DirectSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final String[] SCALES = {
    "", "thousand", "million", "billion", "trillion", "quadrillion", "quintillion", "sextillion",
    "septillion", "octillion", "nonillion", "decillion", "undecillion", "duodecillion", "tredecillion",
    "quattuordecillion", "quindecillion", "sexdecillion", "septendecillion", "octodecillion", "novemdecillion", "vigintillion"
  };

  private final List<Polynomial<Z>> mCounts = new ArrayList<>();
  private final List<Integer> mOrder = new ArrayList<>();
  private final String[] mNames;
  private Z mN;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param groups number of groups of three digits
   * @param alphabetical break ties alphabetically rather than numerically
   */
  protected A052193(final int offset, final int groups, final boolean alphabetical) {
    super(offset);
    mN = Z.valueOf(offset);
    mNames = new String[1000 * groups];
    final Polynomial<Z> lengths = RING.empty();
    for (int k = 1; k < 1000; ++k) {
      final String name = English.SINGLETON.toText(k).replace(" and ", "").replace(" ", "").replace("-", "");
      while (lengths.size() <= name.length()) {
        lengths.add(Z.ZERO);
      }
      lengths.set(name.length(), lengths.coeff(name.length()).add(1));
      for (int j = 0; j < groups; ++j) {
        mNames[1000 * j + k] = name + SCALES[j];
      }
    }
    // Coefficients count suffixes by length, including the empty suffix.
    mCounts.add(RING.one());
    for (int j = 0; j < groups; ++j) {
      mCounts.add(RING.multiply(mCounts.get(j), RING.add(RING.one(), lengths.shift(SCALES[j].length()))));
      for (int k = 1; k < 1000; ++k) {
        mOrder.add(1000 * j + k);
      }
    }
    if (alphabetical) {
      mOrder.sort(Comparator.comparing(k -> mNames[k]));
    }
  }

  /** Construct the sequence. */
  public A052193() {
    this(1, 22, true);
  }

  @Override
  public Z a(final Z n) {
    Z rank = n.subtract(getOffset());
    int groups = mCounts.size() - 1;
    final Polynomial<Z> counts = mCounts.get(groups);
    int len = 1;
    while (len <= counts.degree() && rank.compareTo(counts.coeff(len)) >= 0) {
      rank = rank.subtract(counts.coeff(len++));
    }
    if (len > counts.degree() || rank.signum() < 0) {
      return null;
    }
    Z res = Z.ZERO;
    while (len > 0) {
      for (final int k : mOrder) {
        final int g = k / 1000;
        final int rest = len - mNames[k].length();
        if (g < groups && rest >= 0) {
          final Z count = mCounts.get(g).coeff(rest);
          if (rank.compareTo(count) < 0) {
            res = res.add(Z.TEN.pow(3L * g).multiply(k % 1000));
            groups = g;
            len = rest;
            break;
          }
          rank = rank.subtract(count);
        }
      }
    }
    return res;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    final Z t = a(mN);
    mN = mN.add(1);
    return t;
  }
}
