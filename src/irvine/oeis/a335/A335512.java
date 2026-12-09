package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335512 Numbers k such that the k-th composition in standard order (A066099) matches the pattern (1,1,1).
 * @author Gregory Morse
 */
public class A335512 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335512() {
    super(1, p -> containsPattern(p, 1, 1, 1));
  }
}
