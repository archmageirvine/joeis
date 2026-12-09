package irvine.oeis.a351;

import irvine.oeis.CompositionRunFilter;

/**
 * A351290 Numbers k such that the k-th composition in standard order has all distinct runs.
 * @author Gregory Morse
 */
public class A351290 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A351290() {
    super(1, p -> distinctRuns(p));
  }
}
