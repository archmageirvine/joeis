package irvine.oeis.a087;

import irvine.oeis.FilterNumberSequence;

/**
 * A087743 Numbers m &gt;= 3 with property that the remainder when m is divided by k (for 3 &lt;= k &lt;= m-2) is not 1.
 * @author Sean A. Irvine
 */
public class A087743 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A087743() {
    super(1, 3, m -> {
      for (long k = 3; k <= m - 2; ++k) {
        if (m % k == 1) {
          return false;
        }
      }
      return true;
    });
  }
}
