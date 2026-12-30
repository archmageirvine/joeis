package irvine.oeis.a378;

import java.util.Arrays;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterNumberSequence;

/**
 * A378073 Positive integers that are digitally balanced in some integer base b &gt;= 2.
 * @author Gregory Morse
 */
public class A378073 extends FilterNumberSequence {

  /**
   * Construct the sequence.
   * @param required minimum number of bases
   */
  protected A378073(final int required) {
    super(1, n -> {
      int count = 0;
      for (int b = 2; ; ++b) {
        final int[] digits = ZUtils.digitCounts(n, b);
        if (Arrays.stream(digits).sum() < b) {
          return false;
        }
        if (Arrays.stream(digits).allMatch(k -> k == digits[0]) && ++count == required) {
          return true;
        }
      }
    });
  }

  /** Construct the sequence. */
  public A378073() {
    this(1);
  }
}
