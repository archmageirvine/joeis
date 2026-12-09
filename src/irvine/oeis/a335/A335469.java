package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335469 Numbers k such that the k-th composition in standard order (A066099) avoids the pattern (2,1,2).
 * @author Gregory Morse
 */
public class A335469 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335469() {
    super(1, p -> !containsPattern(p, 2, 1, 2));
  }
}
