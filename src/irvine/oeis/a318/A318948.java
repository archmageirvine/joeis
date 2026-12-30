package irvine.oeis.a318;

import irvine.oeis.a000.A000041;
import irvine.oeis.transform.WeightedFactorizations;

/**
 * A318948 Number of ways to choose an integer partition of each factor in a factorization of n.
 * @author Gregory Morse
 */
public class A318948 extends WeightedFactorizations {

  /** Construct the sequence. */
  public A318948() {
    super(1, new A000041(), Mode.UNRESTRICTED);
  }
}
