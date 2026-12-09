package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335482 Numbers k such that the k-th composition in standard order (A066099) matches the pattern (2,3,1).
 * @author Gregory Morse
 */
public class A335482 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335482() {
    super(1, p -> containsPattern(p, 2, 3, 1));
  }
}
