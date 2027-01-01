package irvine.oeis.a185;

import irvine.oeis.FilteredHeronianAreas;

/**
 * A185210 Areas A of the triangles such that A, the sides, the inradius and the radius of the three excircles are integers.
 * @author Gregory Morse
 */
public class A185210 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A185210() {
    super((a, b, c, s, area) -> area % s == 0
      && area % (s - a) == 0 && area % (s - b) == 0 && area % (s - c) == 0);
  }
}
