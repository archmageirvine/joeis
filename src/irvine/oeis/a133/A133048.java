package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A133048 Powerback(n): reverse the decimal expansion of n, drop any leading zeros, then apply the powertrain map of A133500 to the resulting number.
 * of A133500 to the resulting number.
 * @author Gregory Morse
 */
public class A133048 extends LambdaSequence {

  /** Construct the sequence. */
  public A133048() {
    super(0, n -> A133500.powertrain(Functions.REVERSE.z(10, n)));
  }
}
