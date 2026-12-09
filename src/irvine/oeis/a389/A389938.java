package irvine.oeis.a389;

import irvine.oeis.PolygonDissectionSequence;

/**
 * A389938 Number of chiral pairs of polyominoes with n octagonal cells of the hyperbolic regular tiling with Schl\u00e4fli symbol {8,oo}.
 * Schläfli symbol {8,oo}.
 * @author Gregory Morse
 */
public class A389938 extends PolygonDissectionSequence {

  /** Construct the sequence. */
  public A389938() {
    super(4, 8, Mode.CHIRAL);
  }
}
