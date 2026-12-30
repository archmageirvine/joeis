package irvine.oeis.a296;

import irvine.oeis.a001.A001055;
import irvine.oeis.transform.WeightedFactorizations;

/**
 * A296118 Number of ways to choose a factorization of each factor in a strict factorization of n.
 * @author Gregory Morse
 */
public class A296118 extends WeightedFactorizations {

  /** Construct the sequence. */
  public A296118() {
    super(1, new A001055(), Mode.DISTINCT);
  }
}
