package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335477 Numbers k such that the k-th composition in standard order (A066099) matches the pattern (2,2,1).
 * @author Gregory Morse
 */
public class A335477 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335477() {
    super(1, p -> containsPattern(p, 2, 2, 1));
  }
}
