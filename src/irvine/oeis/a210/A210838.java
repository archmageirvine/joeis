package irvine.oeis.a210;

import irvine.oeis.QToothpickWalk;

/**
 * A210838 Coordinates (x,y) of the endpoint of a structure (or curve) formed by Q-toothpicks of size = 1..n. The inflection points are the n-th nodes if n is a triangular number A000217.
 * inflection points are the n-th nodes if n is a triangular number A000217.
 * @author Gregory Morse
 */
public class A210838 extends QToothpickWalk {

  /** Construct the sequence. */
  public A210838() {
    super(Mode.TRIANGULAR, false);
  }
}
