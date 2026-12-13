package irvine.oeis.a333;

import irvine.oeis.CompositionLyndonCounts;
import irvine.oeis.CompositionPartSequence;

/**
 * A333940 Number of Lyndon factorizations of the k-th composition in standard order.
 * @author Gregory Morse
 */
public class A333940 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333940() {
    super(0, 0, p -> CompositionLyndonCounts.factorizations(p, false));
  }
}
