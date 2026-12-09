package irvine.oeis.a353;

import irvine.oeis.CompositionRunFilter;

/**
 * A353427 Numbers k such that the k-th composition in standard order has all run-lengths &gt; 1.
 * @author Gregory Morse
 */
public class A353427 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A353427() {
    super(1, p -> noSingletonRuns(p));
  }
}
