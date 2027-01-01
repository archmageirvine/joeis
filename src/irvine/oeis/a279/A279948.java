package irvine.oeis.a279;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a001.A001248;
import irvine.oeis.gf.GfSequence;

/**
 * A279948 Expansion of (Sum_{k&gt;=1} x^(prime(k)^2))^3.
 * @author Gregory Morse
 */
public class A279948 extends GfSequence {

  /** Construct the sequence. */
  public A279948() {
    super(0, SQ.pow(Series.create(new CharacteristicFunction(0, new A001248())), 3));
  }
}
