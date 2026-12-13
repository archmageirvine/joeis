package irvine.oeis.a333;

import irvine.oeis.CompositionLyndonCounts;
import irvine.oeis.CompositionPartSequence;

/**
 * A333765 Number of co-Lyndon factorizations of the k-th composition in standard order.
 * @author Gregory Morse
 */
public class A333765 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A333765() {
    super(0, 0, p -> CompositionLyndonCounts.factorizations(p, true));
  }
}
