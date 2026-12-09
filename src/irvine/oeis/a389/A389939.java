package irvine.oeis.a389;

import irvine.oeis.PolygonDissectionSequence;

/**
 * A389939 Number of chiral pairs of asymmetric polyominoes with n octagonal cells of the hyperbolic regular tiling with Schl\u00e4fli symbol {8,oo}.
 * with Schläfli symbol {8,oo}.
 * @author Gregory Morse
 */
public class A389939 extends PolygonDissectionSequence {

  /** Construct the sequence. */
  public A389939() {
    super(4, 8, Mode.ASYMMETRIC);
  }
}
