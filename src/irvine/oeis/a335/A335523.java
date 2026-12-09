package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335523 Numbers k such that the k-th composition in standard order (A066099) avoids the pattern (2,1,1).
 * @author Gregory Morse
 */
public class A335523 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335523() {
    super(1, p -> !containsPattern(p, 2, 1, 1));
  }
}
