package irvine.oeis.a305;

import irvine.oeis.FilterPositionSequence;

/**
 * A305055 Numbers n such that the z-density of the integer partition with Heinz number n is 0.
 * @author Gregory Morse
 */
public class A305055 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A305055() {
    super(1, 1, new A305052(), 0);
  }
}
