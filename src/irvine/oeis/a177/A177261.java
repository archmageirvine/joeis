package irvine.oeis.a177;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A177261 Number of derangements of {1,2,...,n} having no adjacent 2-cycles and no adjacent 3-cycles (an adjacent q-cycle is a cycle of the form (i,i+1,i+2,...,i+q-1)).
 * @author Sean A. Irvine
 */
public class A177261 extends GfSequence {

  /** Construct the sequence. */
  public A177261() {
    super(0, Series.createSum("k! * x^k * ( (1-x)/(1-x^4) )^(k+1)", 0));
  }
}

