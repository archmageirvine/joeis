package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A359361 Irregular triangle read by rows whose n-th row lists the partial sums of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A359361 extends HeinzWords {

  /** Construct the sequence. */
  public A359361() {
    super(2, A359361::row);
  }

  private static Z[] row(final int[] p) {
    final Z[] result = new Z[p.length];
    long sum = 0;
    for (int k = 0; k < p.length; ++k) {
      sum += p[k];
      result[k] = Z.valueOf(sum);
    }
    return result;
  }
}
