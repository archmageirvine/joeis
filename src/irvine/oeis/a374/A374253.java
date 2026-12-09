package irvine.oeis.a374;

import irvine.oeis.CompositionRankFilter;

/**
 * A374253 Numbers k such that the k-th composition in standard order matches the patterns (1,2,1) or (2,1,2).
 * @author Gregory Morse
 */
public class A374253 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374253() {
    super(1, p -> containsPattern(p, 1, 2, 1) || containsPattern(p, 2, 1, 2));
  }
}
