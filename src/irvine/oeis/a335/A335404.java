package irvine.oeis.a335;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A335404 Numbers k such that the k-th composition in standard order (A066099) has the same product as sum.
 * @author Gregory Morse
 */
public class A335404 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A335404() {
    super(1, p -> equalProductAndSum(p));
  }
}
