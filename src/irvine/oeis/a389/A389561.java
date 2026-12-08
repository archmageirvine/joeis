package irvine.oeis.a389;

import irvine.oeis.PolygonDissectionSequence;

/**
 * A389561 Number of oriented polyominoes with n heptagonal cells of the hyperbolic regular tiling with Schläfli
 * symbol {7,oo}.
 * @author Gregory Morse
 */
public class A389561 extends PolygonDissectionSequence {

  /** Construct the sequence. */
  public A389561() {
    super(0, 7, Mode.ORIENTED);
  }
}
