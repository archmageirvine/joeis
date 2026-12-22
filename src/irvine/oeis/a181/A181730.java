package irvine.oeis.a181;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.a100.A100208;

/**
 * A181730 Fixed points in A100208.
 * @author Gregory Morse
 */
public class A181730 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A181730() {
    super(1, new A100208(), 1);
  }
}
