package irvine.oeis.a329;

import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A329135 Numbers whose differences of prime indices are an aperiodic word.
 * @author Gregory Morse
 */
public class A329135 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A329135() {
    super(true, p -> CompositionParts.period(differences(p, false)) == p.length - 1);
  }
}
