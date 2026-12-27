package irvine.oeis.a297;

import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a083.A083254;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A297154 Balanced ternary representation of A083254(n), 2*phi(n)-n.
 * @author Gregory Morse
 */
public class A297154 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A297154() {
    super(1, new A083254(), BalancedTernaryCode::encode);
  }
}
