package irvine.oeis.a282;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a025.A025475;
import irvine.oeis.gf.GfSequence;

/**
 * A282289 Expansion of (Sum_{p prime, k&gt;=2} x^(p^k))^4.
 * @author Gregory Morse
 */
public class A282289 extends GfSequence {

  /** Construct the sequence. */
  public A282289() {
    super(0, SQ.pow(Series.create(new CharacteristicFunction(0, new A025475().skip())), 4));
  }
}
