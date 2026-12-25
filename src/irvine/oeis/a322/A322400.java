package irvine.oeis.a322;

import irvine.math.partition.PartitionHypergraphCuts;
import irvine.math.partition.PrimeIndexProfiles;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A322400 Heinz numbers of integer partitions with vertex-connectivity 1.
 * @author Gregory Morse
 */
public class A322400 extends FilterSequence {
  /** Construct the sequence. */
  public A322400() {
    super(1, new A000027(), k -> PartitionHypergraphCuts.connectivity(PrimeIndexProfiles.parts(k), true) == 1);
  }
}
