package irvine.oeis.a373;

import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a177.A177028;

/**
 * A373921 The last entry in the difference table for {the n-th row of A177028 arranged in increasing order}.
 * @author Gregory Morse
 */
public class A373921 extends LambdaSequence {

  /** Construct the sequence. */
  public A373921() {
    super(3, n -> {
      final List<Z> row = A177028.row(n);
      for (int j = row.size() - 1; j > 0; --j) {
        for (int k = 0; k < j; ++k) {
          row.set(k, row.get(k).subtract(row.get(k + 1)));
        }
      }
      return row.get(0);
    });
  }
}
