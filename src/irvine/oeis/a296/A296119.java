package irvine.oeis.a296;

import irvine.oeis.a045.A045778;
import irvine.oeis.transform.WeightedFactorizations;

/**
 * A296119 Number of ways to choose a strict factorization of each factor in a factorization of n.
 * @author Gregory Morse
 */
public class A296119 extends WeightedFactorizations {

  /** Construct the sequence. */
  public A296119() {
    super(1, new A045778(), Mode.UNRESTRICTED);
  }
}
