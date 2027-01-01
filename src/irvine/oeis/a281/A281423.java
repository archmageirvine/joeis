package irvine.oeis.a281;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a006.A006450;
import irvine.oeis.gf.GfSequence;

/**
 * A281423 Expansion of (Sum_{k&gt;=1} x^prime(prime(k)))^2 [even terms only].
 * @author Gregory Morse
 */
public class A281423 extends GfSequence {

  /** Construct the sequence. */
  public A281423() {
    super(0, 2, SQ.pow(Series.create(new CharacteristicFunction(0, new A006450())), 2));
  }
}
