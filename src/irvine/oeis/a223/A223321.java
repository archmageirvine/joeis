package irvine.oeis.a223;

import irvine.oeis.SkewGridColorings;

/**
 * A223321 T(n,k)=Rolling icosahedron footprints: number of nXk 0..11 arrays starting with 0 where 0..11 label vertices of an icosahedron and every array movement to a horizontal or antidiagonal neighbor moves along an icosahedral edge.
 * @author Gregory Morse
 */
public class A223321 extends SkewGridColorings {

  /** Construct the sequence. */
  public A223321() {
    super(icosahedron(), -1, true);
  }
}
