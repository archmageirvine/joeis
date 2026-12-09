package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335468 Numbers k such that the k-th composition in standard order (A066099) matches the pattern (2,1,2).
 * @author Gregory Morse
 */
public class A335468 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335468() {
    super(1, p -> containsPattern(p, 2, 1, 2));
  }
}
