package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A290260 a(n) = number of isolated 0's in the binary representation of n.
 * @author Gregory Morse
 */
public class A290260 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A290260() {
    super(1, Z.ONE, runs -> {
      long count = 0;
      for (int j = 1; j < runs.length; j += 2) {
        if (runs[j] == 1) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
