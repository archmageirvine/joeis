package irvine.oeis.a283;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;

/**
 * A283206 Fixed points of A283192.
 * @author Gregory Morse
 */
public class A283206 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A283206() {
    super(1, 1, new A283192(), FilterSequence.FIXED_POINT);
  }
}
