package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A272800 Flavius Josephus factor of n.
 * @author Gregory Morse
 */
public class A272800 extends LambdaSequence {

  /** Construct the sequence. */
  public A272800() {
    super(1, n -> Z.valueOf(rejection(n)));
  }

  private static long rejection(final long n) {
    long rank = n;
    for (long k = 2; k <= rank; ++k) {
      if (rank % k == 0) {
        return k;
      }
      rank -= rank / k;
    }
    return 0;
  }
}
