package irvine.oeis.a282;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a084.A084092;
import irvine.oeis.gf.GfSequence;

/**
 * A282845 Number of ways to write n as an ordered sum of 6 prime power palindromes (A084092).
 * @author Gregory Morse
 */
public class A282845 extends GfSequence {

  /** Construct the sequence. */
  public A282845() {
    super(0, SQ.pow(Series.create(new CharacteristicFunction(0, new A084092())), 6));
  }
}
