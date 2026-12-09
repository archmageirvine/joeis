package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335466 Numbers k such that the k-th composition in standard order (A066099) matches (1,2,1).
 * @author Gregory Morse
 */
public class A335466 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335466() {
    super(1, p -> containsPattern(p, 1, 2, 1));
  }
}
