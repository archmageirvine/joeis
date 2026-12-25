package irvine.oeis.a322;

import irvine.math.partition.PartitionHypergraphCuts;
import irvine.math.partition.PrimeIndexProfiles;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322338 Edge-connectivity of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A322338 extends LambdaSequence {
  /** Construct the sequence. */
  public A322338() {
    super(1, n -> Z.valueOf(PartitionHypergraphCuts.connectivity(PrimeIndexProfiles.parts(Z.valueOf(n)), false)));
  }
}
