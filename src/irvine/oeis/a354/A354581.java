package irvine.oeis.a354;

import irvine.oeis.CompositionRunFilter;

/**
 * A354581 Numbers k such that the k-th composition in standard order is rucksack, meaning every distinct partial run has a different sum.
 * @author Gregory Morse
 */
public class A354581 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A354581() {
    super(0, p -> rucksack(p));
  }
}
