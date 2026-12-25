package irvine.oeis.a325;

import java.util.Arrays;

import irvine.math.partition.PrimeIndexPartition;
import irvine.math.partition.PrimeIndexProfiles;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325035 Product of sums of the multisets of prime indices of each prime index of 2 * n + 1.
 * @author Gregory Morse
 */
public class A325035 extends LambdaSequence {
  /** Construct the sequence. */
  public A325035() {
    super(0, n -> Arrays.stream(PrimeIndexProfiles.parts(Z.valueOf(n).multiply2().add(1)))
        .map(p -> new PrimeIndexPartition(p).weight()).reduce(Z.ONE, Z::multiply));
  }
}
