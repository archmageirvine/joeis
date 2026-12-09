package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335524 Numbers k such that the k-th composition in standard order (A066099) avoids the pattern (2,2,1).
 * @author Gregory Morse
 */
public class A335524 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335524() {
    super(1, p -> !containsPattern(p, 2, 2, 1));
  }
}
