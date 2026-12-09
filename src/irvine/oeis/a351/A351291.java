package irvine.oeis.a351;

import irvine.oeis.CompositionRunFilter;

/**
 * A351291 Numbers k such that the k-th composition in standard order does not have all distinct runs.
 * @author Gregory Morse
 */
public class A351291 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A351291() {
    super(1, p -> !distinctRuns(p));
  }
}
