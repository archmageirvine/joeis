package irvine.oeis.a004;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a010.A010815;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A004033 Theta series of lattice A_2 tensor E_8 (dimension 16, det. 6561, min. norm 4). Also theta series of Eisenstein version of E_8 lattice.
 * @author Sean A. Irvine
 */
public class A004033 extends IntegerGfSequence {

  // After Michael Somos
  private static Series<Q> gf() {
    final Series<Q> eta = Series.create(new A010815());
    final Series<Q> eta3 = SQ.substitute(eta, 3);
    final Series<Q> eta9 = SQ.substitute(eta, 9);
    final Series<Q> a = SQ.divide(SQ.add(SQ.pow(eta, 3), SQ.multiply(SQ.shift(SQ.pow(eta9, 3), 1), Q.NINE)), eta3);
    final Series<Q> b = SQ.multiply(SQ.shift(SQ.pow(SQ.multiply(eta, eta3), 6), 1), new Q(48));
    return SQ.multiply(SQ.square(a), SQ.subtract(SQ.pow(a, 6), b));
  }

  /** Construct the sequence. */
  public A004033() {
    super(0, gf());
  }
}
