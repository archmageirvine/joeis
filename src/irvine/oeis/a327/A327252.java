package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.LambdaSequence;

/**
 * A327252 Balanced reversed ternary: Write n as ternary, reverse the order of the digits, then replace all 2's with (-1)'s.
 * @author Gregory Morse
 */
public class A327252 extends LambdaSequence {

  /** Construct the sequence. */
  public A327252() {
    super(0, n -> BalancedTernaryCode.decode(new Z(new StringBuilder(Long.toString(n, 3)).reverse(), 3)));
  }
}
