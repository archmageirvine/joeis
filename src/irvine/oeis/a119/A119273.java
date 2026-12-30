package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A119273 Absolute value of the difference between largest square and largest cube each with n decimal digits.
 * @author Gregory Morse
 */
public class A119273 extends LambdaSequence {

  /** Construct the sequence. */
  public A119273() {
    super(1, n -> {
      final Z top = Z.TEN.pow(n).subtract(1);
      return top.sqrt().square().subtract(top.root(3).pow(3)).abs();
    });
  }
}
