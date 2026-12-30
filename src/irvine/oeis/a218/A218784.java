package irvine.oeis.a218;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a213.A213729;

/**
 * A218784 Positions where the parity of A179016 changes, i.e., where the runs of A213729 begin.
 * @author Gregory Morse
 */
public class A218784 extends PrependSequence {

  /** Construct the sequence. */
  public A218784() {
    super(0, new FilterPositionSequence(1, 1, new DifferenceSequence(new A213729()), k -> !k.isZero()), 0);
  }
}
