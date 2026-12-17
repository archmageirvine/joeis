package irvine.oeis.a117;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a008.A008575;

/**
 * A117883 Alternate numbers on a dartboard, read clockwise.
 * @author Georg Fischer
 */
public class A117883 extends FiniteSequence {

  private static int[] alternate() {
    final A008575 sectors = new A008575();
    final int[] res = new int[10];
    for (int k = 0; k < res.length; ++k) {
      res[k] = sectors.next().intValue();
      sectors.next();
    }
    return res;
  }

  /** Construct the sequence. */
  public A117883() {
    super(1, FINITE, alternate());
  }
}
