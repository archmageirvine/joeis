package irvine.oeis.a329;

import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A329133 Numbers whose augmented differences of prime indices are an aperiodic sequence.
 * @author Gregory Morse
 */
public class A329133 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A329133() {
    super(true, p -> CompositionParts.period(augmented(p)) == p.length);
  }
}
