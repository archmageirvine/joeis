package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A257990 The side-length of the Durfee square of the partition having Heinz number n.
 * @author Gregory Morse
 */
public class A257990 extends HeinzWords {

  /** Construct the sequence. */
  public A257990() {
    super(A257990::durfee);
  }

  private static Z durfee(final int[] p) {
    int k = 0;
    while (k < p.length && p[k] > k) {
      ++k;
    }
    return Z.valueOf(k);
  }
}
