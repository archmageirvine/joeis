package irvine.oeis.a389;

import irvine.oeis.PolygonDissectionSequence;

/**
 * A389563 Number of achiral polyominoes with n heptagonal cells of the hyperbolic regular tiling with Schläfli
 * symbol {7,oo}.
 * @author Gregory Morse
 */
public class A389563 extends PolygonDissectionSequence {

  /** Construct the sequence. */
  public A389563() {
    super(0, 7, Mode.ACHIRAL);
  }
}
