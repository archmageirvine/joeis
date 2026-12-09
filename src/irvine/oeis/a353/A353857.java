package irvine.oeis.a353;

import irvine.oeis.CompositionRunFilter;

/**
 * A353857 Numbers k such that the k-th composition in standard order has run-sum trajectory ending in a singleton.
 * @author Gregory Morse
 */
public class A353857 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A353857() {
    super(1, p -> singleRunSum(p));
  }
}
