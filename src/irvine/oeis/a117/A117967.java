package irvine.oeis.a117;

import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A117967 Positive part of inverse of A117966; write n in balanced ternary and then replace (-1)'s with 2's.
 * @author Gregory Morse
 */
public class A117967 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A117967() {
    super(0, new A001477(), BalancedTernaryCode::encode);
  }
}
