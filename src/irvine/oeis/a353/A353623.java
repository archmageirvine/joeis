package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A353623 a(n) is the least k &gt; 0 such that n and k*n can be added without carries in balanced ternary.
 * @author Gregory Morse
 */
public class A353623 extends LambdaSequence {

  /** Construct the sequence. */
  public A353623() {
    super(0, n -> Z.valueOf(BalancedTernaryArithmetic.multiplier(n)));
  }
}
