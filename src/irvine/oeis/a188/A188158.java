package irvine.oeis.a188;

import irvine.oeis.FilteredHeronianAreas;

/**
 * A188158 Area A of the triangles such that A and the sides are integers.
 * @author Gregory Morse
 */
public class A188158 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A188158() {
    super((a, b, c, s, area) -> true);
  }
}
