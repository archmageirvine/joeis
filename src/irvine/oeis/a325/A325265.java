package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325265 Numbers with sum of omega-sequence &gt; 4.
 * @author Gregory Morse
 */
public class A325265 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325265() {
    super(false, p -> sum(PartitionFrequencies.omega(p)) > 4);
  }
}
