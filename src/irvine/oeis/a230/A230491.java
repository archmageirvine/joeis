package irvine.oeis.a230;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilteredHeronianAreas;

/**
 * A230491 Integer areas of the integer-sided triangles such that the length of the inradius is a square.
 * @author Gregory Morse
 */
public class A230491 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A230491() {
    super((a, b, c, s, area) -> area % s == 0 && Predicates.SQUARE.is(area / s));
  }
}
