package irvine.oeis.a102;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a089.A089333;

/**
 * A102628 Number of partitions of n in which the number of parts is relatively prime to n.
 * @author Gregory Morse
 */
public class A102628 extends A089333 {

  /** Construct the sequence. */
  public A102628() {
    super(1, k -> true);
  }

  @Override
  protected void accumulate(final Z[] counts, final Z[] row, final int k) {
    for (int n = k; n < counts.length; ++n) {
      if (Functions.GCD.i(n, k) == 1) {
        counts[n] = counts[n].add(row[n]);
      }
    }
  }
}
