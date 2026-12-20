package irvine.oeis.a027;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a010.A010815;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A027859 Theta series of odd Leech lattice (the unique unimodular 24-dimensional lattice with minimal norm 3).
 * @author Sean A. Irvine
 */
public class A027859 extends IntegerGfSequence {

  private static Series<Q> gf() {
    final Series<Q> eta = Series.create(new A010815());
    final Series<Q> eta2 = SQ.substitute(eta, 2);
    final Series<Q> t = SQ.multiply(eta, SQ.substitute(eta, 4));
    final Series<Q> u = SQ.divide(SQ.pow(eta2, 40), SQ.pow(t, 16));
    final Series<Q> v = SQ.shift(SQ.pow(SQ.divide(t, eta2), 8), 1);
    return SQ.multiply(u, SQ.add(SQ.square(u), SQ.multiply(SQ.multiply(v, SQ.subtract(v, u)), new Q(48))));
  }

  /** Construct the sequence. */
  public A027859() {
    super(0, gf());
  }
}
