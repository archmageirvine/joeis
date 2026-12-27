package irvine.oeis.a338;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.a335.A335615;

/**
 * A338499 Fixed points of A335615.
 * @author Gregory Morse
 */
public class A338499 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A338499() {
    super(1, new A335615());
  }
}
