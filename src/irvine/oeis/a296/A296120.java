package irvine.oeis.a296;

import irvine.oeis.a045.A045778;
import irvine.oeis.transform.WeightedFactorizations;

/**
 * A296120 Number of ways to choose a strict factorization of each factor in a strict factorization of n.
 * @author Gregory Morse
 */
public class A296120 extends WeightedFactorizations {

  /** Construct the sequence. */
  public A296120() {
    super(1, new A045778(), Mode.DISTINCT);
  }
}
