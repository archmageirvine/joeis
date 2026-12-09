package irvine.oeis.a210;

import irvine.oeis.QToothpickWalk;

/**
 * A210841 Coordinates (x,y) of the endpoint of a structure (or curve) formed by Q-toothpicks of size = 1..n. The inflection points are the n-th nodes if n is prime.
 * inflection points are the n-th nodes if n is prime.
 * @author Gregory Morse
 */
public class A210841 extends QToothpickWalk {

  /** Construct the sequence. */
  public A210841() {
    super(Mode.SCALED_PRIME, false);
  }
}
