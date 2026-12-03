package irvine.oeis.a117;

import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A117968 Negative part of inverse of A117966; write -n in balanced ternary and then replace (-1)'s with 2's.
 * @author Gregory Morse
 */
public class A117968 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A117968() {
    super(1, new A000027(), n -> BalancedTernaryCode.encode(n.negate()));
  }
}
