package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A087993 Numbers k for which the quotient q(k)=(k+rev(k))/abs(k-rev(k)) is an integer.
 * @author Sean A. Irvine
 */
public class A087993 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A087993() {
    super(1, k -> {
      final long r = Functions.REVERSE.l(k);
      return r != k && (k + r) % Math.abs(k - r) == 0;
    });
  }
}

