package irvine.oeis.a317;

import irvine.oeis.NormalPartitionSequence;
import irvine.oeis.PartitionRuns;

/**
 * A317245 Number of supernormal integer partitions of n.
 * @author Gregory Morse
 */
public class A317245 extends NormalPartitionSequence {

  /** Construct the sequence. */
  public A317245() {
    super(PartitionRuns.SUPERNORMAL);
  }
}
