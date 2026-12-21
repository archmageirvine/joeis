package irvine.oeis.a382;

import irvine.oeis.CompositionParts;
import irvine.oeis.PrimeFactorWords;

/**
 * A382876 Number of ways to permute the prime indices of n so that the run-sums are all different.
 * @author Gregory Morse
 */
public class A382876 extends PrimeFactorWords {

  /** Construct the sequence. */
  public A382876() {
    super(1, w -> CompositionParts.allDistinct(CompositionParts.runSums(w)));
  }
}
