package irvine.oeis.a355;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.math.z.Z;
import irvine.oeis.InverseSequence;
import irvine.oeis.LambdaSequence;

/**
 * A355734 Least k such that there are exactly n multisets that can be obtained by choosing a divisor of each prime index of k.
 * @author Gregory Morse
 */
public class A355734 extends InverseSequence {
  /** Construct the sequence. */
  public A355734() {
    super(1, 1, new LambdaSequence(1, n -> PrimeIndexProfiles.divisorChoices(Z.valueOf(n), PrimeIndexProfiles.Choice.MULTISET)));
  }
}
