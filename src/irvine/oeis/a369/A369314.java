package irvine.oeis.a369;

import irvine.oeis.PolygonDissectionSequence;

/**
 * A369314 Number of chiral pairs of polyominoes composed of n triangular cells of the hyperbolic regular tiling
 * with Schläfli symbol {3,oo}.
 * @author Gregory Morse
 */
public class A369314 extends PolygonDissectionSequence {

  /** Construct the sequence. */
  public A369314() {
    super(4, 3, Mode.CHIRAL);
  }
}
