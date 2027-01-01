package irvine.oeis.a230;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilteredHeronianAreas;

/**
 * A230195 Integer areas A of the triangles such that A and the sides are integers, and the length of the inradius is a prime number.
 * @author Gregory Morse
 */
public class A230195 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A230195() {
    super((a, b, c, s, area) -> area % s == 0 && Predicates.PRIME.is(area / s));
  }
}
