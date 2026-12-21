package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325266 Numbers whose adjusted frequency depth equals their number of prime factors counted with multiplicity.
 * @author Gregory Morse
 */
public class A325266 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325266() {
    super(true, p -> PartitionFrequencies.omega(p).length == p.length);
  }
}
