package irvine.oeis.a282;

import irvine.math.series.Series;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a071.A071251;
import irvine.oeis.gf.GfSequence;

/**
 * A282585 Number of ways to write n as an ordered sum of 3 squarefree palindromes (A071251).
 * @author Gregory Morse
 */
public class A282585 extends GfSequence {

  /** Construct the sequence. */
  public A282585() {
    super(0, SQ.pow(Series.create(new CharacteristicFunction(0, new A071251())), 3));
  }
}
