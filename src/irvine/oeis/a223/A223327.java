package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223327 Rolling cube footprints: number of n X n 0..7 arrays starting with 0 where 0..7 label vertices of a cube and every array movement to a horizontal or antidiagonal neighbor moves along a corresponding cube edge.
 * @author Gregory Morse
 */
public class A223327 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223327() {
    super(cube(), 0, true);
  }
}
