package irvine.oeis.a258;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.a055.A055266;

/**
 * A258743 Fixed points in A055266.
 * @author Gregory Morse
 */
public class A258743 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A258743() {
    super(1, new A055266(), 1);
  }
}
