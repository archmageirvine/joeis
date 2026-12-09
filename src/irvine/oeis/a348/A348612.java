package irvine.oeis.a348;

import irvine.oeis.CompositionRankFilter;

/**
 * A348612 Numbers k such that the k-th composition in standard order is not an anti-run, i.e., has adjacent equal parts.
 * @author Gregory Morse
 */
public class A348612 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A348612() {
    super(1, p -> !isAntiRun(p));
  }
}
