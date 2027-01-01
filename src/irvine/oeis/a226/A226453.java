package irvine.oeis.a226;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilteredHeronianAreas;

/**
 * A226453 Integer areas of integer-sided triangles where at least one side is of prime length.
 * @author Gregory Morse
 */
public class A226453 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A226453() {
    super((a, b, c, s, area) -> Predicates.PRIME.is(a) || Predicates.PRIME.is(b) || Predicates.PRIME.is(c));
  }
}
