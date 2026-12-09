package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335522 Numbers k such that the k-th composition in standard order (A066099) avoids the pattern (1,1,2).
 * @author Gregory Morse
 */
public class A335522 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335522() {
    super(1, p -> !containsPattern(p, 1, 1, 2));
  }
}
