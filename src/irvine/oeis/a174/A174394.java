package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A174394 Fourth root of largest n-digit number with exactly five divisors.
 * @author Gregory Morse
 */
public class A174394 extends LambdaSequence {

  /** Construct the sequence. */
  public A174394() {
    super(2, n -> Functions.PREV_PRIME.z(Z.TEN.pow(n).root(4).add(1)));
  }
}
