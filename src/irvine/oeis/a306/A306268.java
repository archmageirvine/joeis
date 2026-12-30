package irvine.oeis.a306;

import irvine.oeis.a050.A050326;
import irvine.oeis.transform.WeightedFactorizations;

/**
 * A306268 Number of ways to choose a strict factorization into squarefree factors of each factor in a strict factorization of n.
 * @author Gregory Morse
 */
public class A306268 extends WeightedFactorizations {

  /** Construct the sequence. */
  public A306268() {
    super(1, new A050326(), Mode.DISTINCT);
  }
}
