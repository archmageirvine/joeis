package irvine.oeis.a275;

import irvine.oeis.SquareSpiralSpoke;
import irvine.oeis.a274.A274640;

/**
 * A275877 Numbers on the East-West axis of A274640 in order of appearance.
 * @author Gregory Morse
 */
public class A275877 extends SquareSpiralSpoke {

  /** Construct the sequence. */
  public A275877() {
    super(1, new A274640(), 1, 0, false);
  }
}
