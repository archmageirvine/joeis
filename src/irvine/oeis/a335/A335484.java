package irvine.oeis.a335;

import irvine.oeis.CompositionRankFilter;

/**
 * A335484 Numbers k such that the k-th composition in standard order (A066099) matches the pattern (3,2,1).
 * @author Gregory Morse
 */
public class A335484 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A335484() {
    super(1, p -> containsPattern(p, 3, 2, 1));
  }
}
