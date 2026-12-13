package irvine.oeis.a354;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A354904
 * @author Gregory Morse
 */
public class A354904 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A354904() {
    super(1, p -> CompositionParts.divisorChoices(p, true).isZero());
  }
}
