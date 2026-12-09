package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335483 Numbers k such that the k-th composition in standard order (A066099) matches the pattern (3,1,2).
 * @author Gregory Morse
 */
public class A335483 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335483() {
    super(1, p -> containsPattern(p, 3, 1, 2));
  }
}
