package irvine.oeis.a282;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a005.A005117;
import irvine.oeis.a025.A025475;
import irvine.oeis.gf.GfSequence;

/**
 * A282290 Expansion of (Sum_{p prime, i&gt;=2} x^(p^i))*(Sum_{j&gt;=2} mu(j)^2*x^j), where mu() is the Moebius function (A008683).
 * @author Gregory Morse
 */
public class A282290 extends GfSequence {

  /** Construct the sequence. */
  public A282290() {
    super(0, SQ.multiply(Series.create(new CharacteristicFunction(0, new A025475().skip())),
      Series.create(new CharacteristicFunction(0, new A005117().skip()))));
  }
}
