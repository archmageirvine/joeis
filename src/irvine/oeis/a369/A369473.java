package irvine.oeis.a369;

import irvine.oeis.PolygonDissectionSequence;

/**
 * A369473 Number of chiral pairs of polyominoes composed of n hexagonal cells of the hyperbolic regular tiling with Schl\u00e4fli symbol {6,oo}.
 * Schläfli symbol {6,oo}.
 * @author Gregory Morse
 */
public class A369473 extends PolygonDissectionSequence {

  /** Construct the sequence. */
  public A369473() {
    super(4, 6, Mode.CHIRAL);
  }
}
