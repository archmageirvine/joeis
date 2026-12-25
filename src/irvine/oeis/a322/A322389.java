package irvine.oeis.a322;

import irvine.math.partition.PartitionHypergraphCuts;
import irvine.math.partition.PrimeIndexProfiles;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322389 Vertex-connectivity of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A322389 extends LambdaSequence {
  /** Construct the sequence. */
  public A322389() {
    super(1, n -> Z.valueOf(PartitionHypergraphCuts.connectivity(PrimeIndexProfiles.parts(Z.valueOf(n)), true)));
  }
}
