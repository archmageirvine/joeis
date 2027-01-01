package irvine.oeis.a282;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a001.A001358;
import irvine.oeis.a006.A006450;
import irvine.oeis.gf.GfSequence;

/**
 * A282355 Expansion of (Sum_{i&gt;=1} x^prime(prime(i)))*(Sum_{j = p*q, p prime, q prime} x^j).
 * @author Gregory Morse
 */
public class A282355 extends GfSequence {

  /** Construct the sequence. */
  public A282355() {
    super(0, SQ.multiply(Series.create(new CharacteristicFunction(0, new A006450())),
      Series.create(new CharacteristicFunction(0, new A001358()))));
  }
}
