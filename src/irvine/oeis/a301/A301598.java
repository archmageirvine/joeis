package irvine.oeis.a301;

import irvine.oeis.a281.A281113;
import irvine.oeis.transform.WeightedFactorizations;

/**
 * A301598 Number of thrice-factorizations of n.
 * @author Gregory Morse
 */
public class A301598 extends WeightedFactorizations {

  /** Construct the sequence. */
  public A301598() {
    super(1, new A281113(), Mode.UNRESTRICTED);
  }
}
