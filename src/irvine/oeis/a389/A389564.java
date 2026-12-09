package irvine.oeis.a389;

import irvine.oeis.PolygonDissectionSequence;

/**
 * A389564 Number of chiral pairs of asymmetric polyominoes with n heptagonal cells of the hyperbolic regular tiling with Schl\u00e4fli symbol {7,oo}.
 * with Schläfli symbol {7,oo}.
 * @author Gregory Morse
 */
public class A389564 extends PolygonDissectionSequence {

  /** Construct the sequence. */
  public A389564() {
    super(4, 7, Mode.ASYMMETRIC);
  }
}
