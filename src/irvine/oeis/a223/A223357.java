package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223357 T(n,k)=Rolling cube face footprints: number of nXk 0..5 arrays starting with 0 where 0..5 label faces of a cube and every array movement to a horizontal or antidiagonal neighbor moves across a corresponding cube edge.
 * @author Gregory Morse
 */
public class A223357 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223357() {
    super(facePairs(), -1, true);
  }
}
