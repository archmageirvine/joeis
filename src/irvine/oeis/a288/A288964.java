package irvine.oeis.a288;

import irvine.oeis.gf.EgfSequence;

/**
 * A288964 Number of key comparisons to sort all n! permutations of n elements by quicksort.
 *
 * E.g.f.: -2*log(1-x)/(1-x)^2 - 2*x/(1-x)^2
 * @author Georg Fischer
 */
public class A288964 extends EgfSequence {

  /** Construct the sequence. */
  public A288964() {
    super(0, "(-((2*log((1-x)))/((1-x)^2)))-((2*x)/((1-x)^2))");
  }
}
