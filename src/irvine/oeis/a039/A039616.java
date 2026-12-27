package irvine.oeis.a039;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A039616 Solution to a "self-describing sequence" puzzle of Raphael Robinson.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A039616 extends FiniteSequence {

  private static boolean search(final int[] counts, final int k, final int left) {
    if (k == counts.length) {
      if (left != 0) {
        return false;
      }
      final int[] actual = new int[10];
      Arrays.fill(actual, 1); // The ten digit labels.
      for (int n : counts) {
        while (n > 0) {
          ++actual[n % 10];
          n /= 10;
        }
      }
      return Arrays.equals(counts, actual);
    }
    for (int c = 1; c <= left - (9 - k); ++c) {
      counts[k] = c;
      if (search(counts, k + 1, left - c)) {
        return true;
      }
    }
    return false;
  }

  /**
   * Construct the sequence.
   * @param digits total number of decimal digits, including the labels
   */
  protected A039616(final int digits) {
    super(0, FINITE, new Z[0]);
    final int[] counts = new int[10];
    if (!search(counts, 0, digits)) {
      throw new IllegalStateException();
    }
    for (int d = 0; d < 10; ++d) {
      add(Z.valueOf(counts[d]));
      add(Z.valueOf(d));
    }
  }

  /** Construct the sequence. */
  public A039616() {
    this(20);
  }
}
