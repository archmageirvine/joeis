package irvine.oeis.a105;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A105072 Number of permutations on [n] whose local maxima are in ascending order.
 * @author Georg Fischer
 */
public class A105072 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A105072() {
    super(1, 0, 1, "exp((6*x-1+exp(2*x))/4)");
  }
}
