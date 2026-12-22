package irvine.oeis.a125;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a120.A120292;

/**
 * A125716 Numbers n such that A120292(n) = 1.
 * @author Gregory Morse
 */
public class A125716 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A125716() {
    super(1, 1, new A120292(), 1);
  }
}
