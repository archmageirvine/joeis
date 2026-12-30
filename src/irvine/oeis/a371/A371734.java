package irvine.oeis.a371;

import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.PrimeIndexPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371734 Maximal length of a factorization of n into factors &gt; 1 all having different sums of prime indices.
 * @author Gregory Morse
 */
public class A371734 extends LambdaSequence {

  /** Construct the sequence. */
  public A371734() {
    super(1, n -> FactorizationProfile.reduce(Z.valueOf(n), parts -> {
      final Set<Z> sums = new HashSet<>();
      for (final Z d : parts) {
        if (!sums.add(new PrimeIndexPartition(d).weight())) {
          return Z.ZERO;
        }
      }
      return Z.valueOf(parts.size());
    }, Z::max));
  }
}
