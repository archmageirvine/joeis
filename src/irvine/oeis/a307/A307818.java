package irvine.oeis.a307;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a240.A240718;

/**
 * A307818 Numbers k such that A240718(k) = 0.
 * @author Gregory Morse
 */
public class A307818 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A307818() {
    super(1, 1, new A240718(), 0);
  }
}
