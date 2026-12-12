package irvine.oeis.a400;

import irvine.math.group.ReducedTotientRange;
import irvine.oeis.FilterSequence;
import irvine.oeis.a396.A396684;

/**
 * A400856 Numbers m such that there exists k such that the multiplicative group of squares modulo k is cyclic of order m.
 * @author Gregory Morse
 */
public class A400856 extends FilterSequence {

  /** Construct the sequence. */
  public A400856() {
    super(new A396684(), n -> !ReducedTotientRange.squareCountPreimages(n, true).isEmpty());
  }
}
