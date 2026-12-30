package irvine.oeis.a007;

import irvine.math.q.Q;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A007133 Number of unlabeled rooted connected strength 3 Eulerian graphs with n nodes.
 * @author Gregory Morse
 */
public class A007133 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A007133() {
    // Mark a fixed vertex and divide out the components not containing it.
    super(1, new A007128() {
      @Override
      protected Q m(final int[] j) {
        return super.m(j).multiply(j[1]);
      }
    }, new A007128().prepend(1));
  }
}
