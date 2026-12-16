package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223326 Rolling icosahedron footprints: number of 6Xn 0..11 arrays starting with 0 where 0..11 label vertices of an icosahedron and every array movement to a horizontal or antidiagonal neighbor moves along an icosahedral edge.
 * @author Gregory Morse
 */
public class A223326 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223326() {
    super(icosahedron(), -6, true);
  }
}
