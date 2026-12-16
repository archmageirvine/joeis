package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223353 Rolling cube footprints: number of n X n 0..5 arrays starting with 0 where 0..5 label faces of a cube and every array movement to a horizontal or antidiagonal neighbor moves across a corresponding cube edge.
 * @author Gregory Morse
 */
public class A223353 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223353() {
    super(facePairs(), 0, true);
  }
}
