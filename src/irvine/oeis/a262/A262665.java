package irvine.oeis.a262;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.a075.A075348;

/**
 * A262665 Fixed points of permutations A075348 and A262663.
 * @author Gregory Morse
 */
public class A262665 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A262665() {
    super(1, new A075348(), 1);
  }
}
