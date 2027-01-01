package irvine.oeis.a353;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A353929 Number of distinct sums of runs (of 0's or 1's) in the binary expansion of n.
 * @author Gregory Morse
 */
public class A353929 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A353929() {
    super(0, Z.ONE, runs -> {
      final HashSet<Integer> sums = new HashSet<>();
      for (int j = 0; j < runs.length; ++j) {
        sums.add((j & 1) == 0 ? runs[j] : 0);
      }
      return Z.valueOf(sums.size());
    });
  }
}
