package irvine.oeis.a329;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a006.A006666;
import irvine.oeis.a006.A006667;

/**
 * A329535 Numbers with twice as many halving steps before reaching 1 in the 3x + 1 problem as tripling steps.
 * @author Gregory Morse
 */
public class A329535 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A329535() {
    super(1, 1, new Combiner(1, new A006666(), new A006667(), (h, t) -> h.subtract(t.multiply2())), 0);
  }
}
