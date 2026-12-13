package irvine.oeis.a391;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A391247 Numbers k such that there are no divisor pair (d, k/d) with 1 &lt; d &lt;= k/d for which k = A048720(k/d, A065621(d)).
 * @author Gregory Morse
 */
public class A391247 extends FilterSequence {

  /** Construct the sequence. */
  public A391247() {
    super(1, new A000027(), n -> A391246.count(n) == 1);
  }
}
