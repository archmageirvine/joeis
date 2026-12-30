package irvine.oeis.a281;

import irvine.oeis.a001.A001055;
import irvine.oeis.transform.WeightedFactorizations;

/**
 * A281113 Number of twice-factorizations of n. Number of ways to choose a postpositive factorization of each part of a postpositive factorization of n.
 * @author Gregory Morse
 */
public class A281113 extends WeightedFactorizations {

  /** Construct the sequence. */
  public A281113() {
    super(2, new A001055(), Mode.UNRESTRICTED);
  }
}
