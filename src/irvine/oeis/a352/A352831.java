package irvine.oeis.a352;

import irvine.oeis.PrimeIndexPredicateSequence;
import irvine.oeis.PrimeIndexStatistics;

/**
 * A352831 Numbers whose weakly increasing prime indices y have exactly one fixed point y(i) = i.
 * @author Gregory Morse
 */
public class A352831 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A352831() {
    super(false, p -> PrimeIndexStatistics.fixedPoints(p) == 1);
  }
}
