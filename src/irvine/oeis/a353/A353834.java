package irvine.oeis.a353;

import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A353834 Nonprime numbers whose prime indices have all equal run-sums.
 * @author Gregory Morse
 */
public class A353834 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A353834() {
    super(true, p -> p.length > 1 && CompositionParts.allEqual(CompositionParts.runSums(p)));
  }
}
