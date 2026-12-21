package irvine.oeis.a284;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A284804 Fixed points of the transform A284803.
 * @author Gregory Morse
 */
public class A284804 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A284804() {
    super(1, new A284803(), 0);
  }
}
