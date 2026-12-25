package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A356735 Number of distinct parts that have neighbors in the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A356735 extends HeinzWords {

  /** Construct the sequence. */
  public A356735() {
    super(A356735::neighbors);
  }

  private static Z neighbors(final int[] p) {
    int count = 0;
    for (int k = 0; k < p.length;) {
      int j = k + 1;
      while (j < p.length && p[j] == p[k]) {
        ++j;
      }
      if (k > 0 && p[k - 1] - p[k] == 1 || j < p.length && p[k] - p[j] == 1) {
        ++count;
      }
      k = j;
    }
    return Z.valueOf(count);
  }
}
