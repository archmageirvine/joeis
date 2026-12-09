package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335481 Numbers k such that the k-th composition in standard order (A066099) matches the pattern (2,1,3).
 * @author Gregory Morse
 */
public class A335481 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335481() {
    super(1, p -> containsPattern(p, 2, 1, 3));
  }
}
