package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223480 T(n,k)=Rolling icosahedron face footprints: number of nXk 0..19 arrays starting with 0 where 0..19 label faces of an icosahedron and every array movement to a horizontal or antidiagonal neighbor moves across an icosahedral edge.
 * @author Gregory Morse
 */
public class A223480 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223480() {
    super(petersen(10, 2), -1, true);
  }
}
