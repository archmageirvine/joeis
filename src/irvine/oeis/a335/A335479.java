package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335479 Numbers k such that the k-th composition in standard order (A066099) matches the pattern (1,2,3).
 * @author Gregory Morse
 */
public class A335479 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335479() {
    super(1, p -> containsPattern(p, 1, 2, 3));
  }
}
