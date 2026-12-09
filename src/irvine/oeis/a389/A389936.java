package irvine.oeis.a389;

import irvine.oeis.PolygonDissectionSequence;

/**
 * A389936 Number of oriented polyominoes with n octagonal cells of the hyperbolic regular tiling with Schl\u00e4fli symbol {8,oo}.
 * symbol {8,oo}.
 * @author Gregory Morse
 */
public class A389936 extends PolygonDissectionSequence {

  /** Construct the sequence. */
  public A389936() {
    super(0, 8, Mode.ORIENTED);
  }
}
