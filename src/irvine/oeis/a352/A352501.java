package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A352501 a(n) is the distance from n to the nearest integer that can be added to n without carries in balanced ternary.
 * @author Gregory Morse
 */
public class A352501 extends LambdaSequence {

  /** Construct the sequence. */
  public A352501() {
    super(0, n -> Z.valueOf(BalancedTernaryArithmetic.distance(n)));
  }
}
