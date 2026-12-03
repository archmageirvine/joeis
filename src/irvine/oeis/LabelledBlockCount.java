package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts marked blocks in set partitions on labelled elements.
 * @author Gregory Morse
 */
public final class LabelledBlockCount {

  private LabelledBlockCount() { }

  /**
   * Mark blocks drawn from a specified subset and satisfying a size progression.
   * @param n number of labels in the set
   * @param allowed number of labels available to the marked block
   * @param min minimum eligible block size
   * @param step difference between successive eligible sizes
   * @return the number of marked partitions
   */
  public static Z count(final long n, final long allowed, final int min, final int step) {
    Z sum = Z.ZERO;
    for (long k = min; k <= allowed; k += step) {
      sum = sum.add(Binomial.binomial(allowed, k).multiply(Functions.BELL.z(n - k)));
    }
    return sum;
  }
}
