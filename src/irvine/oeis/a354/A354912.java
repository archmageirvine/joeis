package irvine.oeis.a354;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A354912
 * @author Gregory Morse
 */
public class A354912 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A354912() {
    super(0, p -> !CompositionParts.divisorChoices(p, true).isZero());
  }
}
