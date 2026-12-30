package irvine.oeis.a296;

import irvine.oeis.a001.A001055;
import irvine.oeis.transform.WeightedFactorizations;

/**
 * A296121 Number of twice-factorizations of n with no repeated factorizations.
 * @author Gregory Morse
 */
public class A296121 extends WeightedFactorizations {

  /** Construct the sequence. */
  public A296121() {
    super(1, new A001055(), Mode.WITHOUT_REPLACEMENT);
  }
}
