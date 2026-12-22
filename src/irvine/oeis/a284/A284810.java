package irvine.oeis.a284;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A284810 Fixed points of the transform A284809.
 * @author Gregory Morse
 */
public class A284810 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A284810() {
    super(1, new A284809(), 0);
  }
}
