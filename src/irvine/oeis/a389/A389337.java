package irvine.oeis.a389;

import irvine.oeis.PolygonDissectionSequence;

/**
 * A389337 Number of chiral pairs of asymmetric polyominoes with n hexagonal cells of the hyperbolic regular tiling with Schl\u00e4fli symbol {6,oo}.
 * with Schläfli symbol {6,oo}.
 * @author Gregory Morse
 */
public class A389337 extends PolygonDissectionSequence {

  /** Construct the sequence. */
  public A389337() {
    super(0, 6, Mode.ASYMMETRIC);
  }
}
