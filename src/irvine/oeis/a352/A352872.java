package irvine.oeis.a352;

import irvine.oeis.PrimeIndexPredicateSequence;
import irvine.oeis.PrimeIndexStatistics;

/**
 * A352872 Numbers whose weakly increasing prime indices y have a fixed point y(i) = i.
 * @author Gregory Morse
 */
public class A352872 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A352872() {
    super(false, p -> PrimeIndexStatistics.fixedPoints(p) > 0);
  }
}
