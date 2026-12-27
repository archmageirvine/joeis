package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.LambdaSequence;

/**
 * A351702 In the balanced ternary representation of n, reverse the order of digits other than the most significant.
 * @author Gregory Morse
 */
public class A351702 extends LambdaSequence {

  /** Construct the sequence. */
  public A351702() {
    super(0, n -> {
      final String s = BalancedTernaryCode.encode(Z.valueOf(n)).toString(3);
      return BalancedTernaryCode.decode(new Z(s.substring(0, 1) + new StringBuilder(s.substring(1)).reverse(), 3));
    });
  }
}
