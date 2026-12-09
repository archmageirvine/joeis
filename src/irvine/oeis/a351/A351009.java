package irvine.oeis.a351;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A351009 Numbers k such that the k-th composition in standard order is a concatenation of distinct twins (x,x).
 * @author Gregory Morse
 */
public class A351009 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A351009() {
    super(1, p -> twins(p, true, false));
  }
}
