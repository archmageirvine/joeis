package irvine.oeis.a374;

import irvine.oeis.CompositionRankFilter;

/**
 * A374254 Numbers k such that the k-th composition in standard order is an anti-run and matches the patterns (1,2,1) or (2,1,2).
 * @author Gregory Morse
 */
public class A374254 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A374254() {
    super(1, p -> isAntiRun(p) && (containsPattern(p, 1, 2, 1) || containsPattern(p, 2, 1, 2)));
  }
}
