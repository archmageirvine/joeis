package irvine.oeis.a322;

import irvine.math.partition.PartitionHypergraphCuts;
import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A322388 Heinz numbers of 2-vertex-connected integer partitions.
 * @author Gregory Morse
 */
public class A322388 extends FilterSequence {
  /** Construct the sequence. */
  public A322388() {
    super(1, new A000027(), k -> PartitionHypergraphCuts.connectivity(PrimeIndexProfiles.parts(k), true) > 1);
  }
}
