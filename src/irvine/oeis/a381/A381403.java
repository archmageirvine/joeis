package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A381403 a(n) is the mode of the multiset of bases and exponents (including exponents = 1) in the prime factorization of n (using smallest mode if multimodal).
 * @author Gregory Morse
 */
public class A381403 extends LambdaSequence {

  static Z mode(final long n, final boolean largest) {
    final Z[] row = A381178.sortedFactorValues(n);
    Z mode = row[0];
    int max = 0;
    int j = 0;
    while (j < row.length) {
      final int k = j++;
      while (j < row.length && row[k].equals(row[j])) {
        ++j;
      }
      final int count = j - k;
      if (count > max || largest && count == max) {
        max = count;
        mode = row[k];
      }
    }
    return mode;
  }

  /** Construct the sequence. */
  public A381403() {
    this(false);
  }

  /**
   * Choose the mode when more than one exists.
   * @param largest whether to choose the largest mode
   */
  protected A381403(final boolean largest) {
    super(2, n -> mode(n, largest));
  }
}
