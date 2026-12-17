package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013148 tanh(tanh(x)+arctan(x))=2*x-20/3!*x^3+872/5!*x^5-82848/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013148 extends EgfSequence {

  /** Construct the sequence. */
  public A013148() {
    super(0, 2, SQ.diff(SeriesParser.parse("tanh((tanh(x)+atan(x)))")));
  }
}
