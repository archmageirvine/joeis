package irvine.oeis.a354;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A354912 Numbers k such that the k-th composition in standard order is the sequence of run-sums of some other composition.
 * @author Gregory Morse
 */
public class A354912 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A354912() {
    super(0, p -> !CompositionParts.divisorChoices(p, true).isZero());
  }
}
