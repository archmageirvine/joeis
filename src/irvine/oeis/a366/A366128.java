package irvine.oeis.a366;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A366128 Least non-subset-sum of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A366128 extends LambdaSequence {

  /** Construct the sequence. */
  public A366128() {
    super(1, n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(Z.valueOf(n));
      return s.leastMissing();
    });
  }
}
