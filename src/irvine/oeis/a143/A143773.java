package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a089.A089333;

/**
 * A143773 Number of partitions of n such that every part is divisible by number of parts.
 * @author Gregory Morse
 */
public class A143773 extends A089333 {

  /** Construct the sequence. */
  public A143773() {
    super(1, k -> true);
  }

  @Override
  protected int maxParts(final int n) {
    // Each of the k parts is at least k.
    return Functions.SQRT.i(n);
  }

  @Override
  protected void accumulate(final Z[] counts, final Z[] row, final int k) {
    for (int n = k; n <= (counts.length - 1) / k; ++n) {
      counts[n * k] = counts[n * k].add(row[n]);
    }
  }
}
