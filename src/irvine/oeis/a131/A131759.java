package irvine.oeis.a131;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitWeightFixedPoints;

/**
 * A131759 Numbers n such that if for every digit K of n you calculate prime(K)^K and sum for all digits you get n (assumes that prime(0)^0 = 1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A131759 extends DigitWeightFixedPoints {

  /** Construct the sequence. */
  public A131759() {
    super(10, d -> d == 0 ? 1 : Functions.PRIME.z(d).pow(d).longValueExact());
  }
}
