package irvine.oeis.a386;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A386497 Number of sets of lists of [n] such that one list is the largest.
 * @author Sean A. Irvine
 */
public class A386497 extends EgfSequence {

  /** Construct the sequence. */
  public A386497() {
    super(0, SQ.add(SQ.one(), Series.createSum("x^k * exp((x - x^k)/(1 - x))", 1)));
  }
}
