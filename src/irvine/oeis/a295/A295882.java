package irvine.oeis.a295;

import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a033.A033879;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A295882 Balanced ternary representation of the deficiency of n, A033879(n).
 * @author Gregory Morse
 */
public class A295882 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A295882() {
    super(1, new A033879(), BalancedTernaryCode::encode);
  }
}
