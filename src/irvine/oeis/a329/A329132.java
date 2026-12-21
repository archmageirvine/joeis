package irvine.oeis.a329;

import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A329132 Numbers whose augmented differences of prime indices are a periodic sequence.
 * @author Gregory Morse
 */
public class A329132 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A329132() {
    super(false, p -> CompositionParts.period(augmented(p)) < p.length);
  }
}
