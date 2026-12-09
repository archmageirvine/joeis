package irvine.oeis.a389;

import irvine.oeis.PolygonDissectionSequence;

/**
 * A389562 Number of chiral pairs of polyominoes with n heptagonal cells of the hyperbolic regular tiling with Schl\u00e4fli symbol {7,oo}.
 * Schläfli symbol {7,oo}.
 * @author Gregory Morse
 */
public class A389562 extends PolygonDissectionSequence {

  /** Construct the sequence. */
  public A389562() {
    super(4, 7, Mode.CHIRAL);
  }
}
