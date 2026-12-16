package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223331 T(n,k)=Rolling cube footprints: number of nXk 0..7 arrays starting with 0 where 0..7 label vertices of a cube and every array movement to a horizontal or antidiagonal neighbor moves along a corresponding cube edge.
 * @author Gregory Morse
 */
public class A223331 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223331() {
    super(cube(), -1, true);
  }
}
