package irvine.oeis.a276;

import irvine.oeis.SquareSpiralSpoke;
import irvine.oeis.a274.A274640;

/**
 * A276036 Numbers on the North-South axis of A274640 in order of appearance.
 * @author Gregory Morse
 */
public class A276036 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A276036() {
    super(1, new A274640(), 0, 1, false);
  }
}
