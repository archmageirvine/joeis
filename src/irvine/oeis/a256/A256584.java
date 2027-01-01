package irvine.oeis.a256;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilteredHeronianAreas;

/**
 * A256584 Integer areas of integer-sided triangles where at least one of the three altitudes is of perfect square length.
 * @author Gregory Morse
 */
public class A256584 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A256584() {
    super((a, b, c, s, area) -> (2 * area % a == 0 && Predicates.SQUARE.is(2 * area / a))
      || (2 * area % b == 0 && Predicates.SQUARE.is(2 * area / b))
      || (2 * area % c == 0 && Predicates.SQUARE.is(2 * area / c)));
  }
}
