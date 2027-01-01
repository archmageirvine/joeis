package irvine.oeis.a284;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a000.A000537;
import irvine.oeis.gf.GfSequence;

/**
 * A284641 Expansion of (Sum_{k&gt;=0} x^(k^2*(k+1)^2/4))^12.
 * @author Gregory Morse
 */
public class A284641 extends GfSequence {

  /** Construct the sequence. */
  public A284641() {
    super(0, SQ.pow(Series.create(new CharacteristicFunction(0, new A000537())), 12));
  }
}
