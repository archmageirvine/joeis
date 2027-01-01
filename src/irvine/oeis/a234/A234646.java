package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A234646 Sum of the distinct prime divisors of n^3 + 1.
 * @author Gregory Morse
 */
public class A234646 extends LambdaSequence {

  /** Construct the sequence. */
  public A234646() {
    super(0, n -> Functions.SOPF.z(Z.valueOf(n).pow(3).add(1)));
  }
}
