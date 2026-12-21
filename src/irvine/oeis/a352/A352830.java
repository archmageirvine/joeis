package irvine.oeis.a352;

import irvine.oeis.PrimeIndexPredicateSequence;
import irvine.oeis.PrimeIndexStatistics;

/**
 * A352830 Numbers whose weakly increasing prime indices y have no fixed points y(i) = i.
 * @author Gregory Morse
 */
public class A352830 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A352830() {
    super(true, p -> PrimeIndexStatistics.fixedPoints(p) == 0);
  }
}
