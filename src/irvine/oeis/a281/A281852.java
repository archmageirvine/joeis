package irvine.oeis.a281;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a000.A000961;
import irvine.oeis.gf.GfSequence;

/**
 * A281852 Expansion of Sum_{p prime, i&gt;=1} x^(p^i) / (1 - Sum_{p prime, j&gt;=1} x^(p^j))^2.
 * @author Gregory Morse
 */
public class A281852 extends GfSequence {

  private static Series<Q> gf() {
    final Series<Q> f = Series.create(new CharacteristicFunction(0, new A000961().skip()));
    return SQ.divide(f, SQ.pow(SQ.subtract(SQ.one(), f), 2));
  }

  /** Construct the sequence. */
  public A281852() {
    super(1, gf());
  }
}
