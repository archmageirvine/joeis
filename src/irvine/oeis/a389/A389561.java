package irvine.oeis.a389;

import irvine.oeis.PolygonDissectionSequence;

/**
 * A389561 Number of oriented polyominoes with n heptagonal cells of the hyperbolic regular tiling with Schl\u00e4fli symbol {7,oo}.
 * symbol {7,oo}.
 * @author Gregory Morse
 */
public class A389561 extends PolygonDissectionSequence {

  /** Construct the sequence. */
  public A389561() {
    super(0, 7, Mode.ORIENTED);
  }
}
