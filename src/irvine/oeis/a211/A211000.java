package irvine.oeis.a211;

import irvine.oeis.QToothpickWalk;

/**
 * A211000 Coordinates (x,y) of the endpoint of a structure (or curve) formed by Q-toothpicks in which the inflection points are the prime numbers A000040.
 * inflection points are the prime numbers A000040.
 * @author Gregory Morse
 */
public class A211000 extends QToothpickWalk {

  /** Construct the sequence. */
  public A211000() {
    super(Mode.PRIME, false);
  }
}
