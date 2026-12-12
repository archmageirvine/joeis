package irvine.oeis.a365;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A365920 Greatest non-subset-sum of the prime indices of n, or 0 if there is none.
 * @author Gregory Morse
 */
public class A365920 extends LambdaSequence {

  /** Construct the sequence. */
  public A365920() {
    super(1, n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(Z.valueOf(n));
      return s.greatestMissing();
    });
  }
}
