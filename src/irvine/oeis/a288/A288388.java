package irvine.oeis.a288;

import irvine.math.predicate.Predicates;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DyckPathPeakLevels;

/**
 * A288388 Number of Dyck paths of semilength n such that the number of peaks in each level is a Fibonacci number.
 * @author Gregory Morse
 */
public class A288388 extends LambdaSequence {

  /** Construct the sequence. */
  public A288388() {
    super(0, new DyckPathPeakLevels(0, Predicates.FIBONACCI::is)::count);
  }
}
