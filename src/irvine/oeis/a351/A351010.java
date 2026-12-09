package irvine.oeis.a351;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A351010 Numbers k such that the k-th composition in standard order is a concatenation of twins (x,x).
 * @author Gregory Morse
 */
public class A351010 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A351010() {
    super(1, p -> twins(p, false, false));
  }
}
