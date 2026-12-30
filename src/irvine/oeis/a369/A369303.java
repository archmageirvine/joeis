package irvine.oeis.a369;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A369303 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused number whose string value contains the comma transform (cf. A367360) of the previous two terms.
 * @author Gregory Morse
 */
public class A369303 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A369303() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    final String comma = String.valueOf(10 * (older % 10) + Integer.toString(last).charAt(0) - '0');
    return Integer.toString(k).contains(comma);
  }
}
