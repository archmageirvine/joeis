package irvine.oeis.a325;

import irvine.math.partition.FrequencyProfiles;
import irvine.math.partition.PrimeIndexProfiles;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A325283 Heinz numbers of integer partitions with maximum adjusted frequency depth for partitions of that sum.
 * @author Gregory Morse
 */
public class A325283 extends FilterSequence {
  /** Construct the sequence. */
  public A325283() {
    super(1, new A000027(), k -> k.equals(Z.TWO) || !k.isOne() && !k.isPrime() && isMaximal(k));
  }

  private static boolean isMaximal(final Z n) {
    int weight = 0;
    for (final Z p : PrimeIndexProfiles.parts(n)) {
      weight = Math.addExact(weight, p.intValueExact());
    }
    return FrequencyProfiles.depth(n) == FrequencyProfiles.maximum(weight);
  }
}
