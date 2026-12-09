package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335467 Numbers k such that the k-th composition in standard order (A066099) avoids the pattern (1,2,1).
 * @author Gregory Morse
 */
public class A335467 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335467() {
    super(1, p -> !containsPattern(p, 1, 2, 1));
  }
}
