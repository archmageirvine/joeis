package irvine.oeis.a323;

import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a004.A004718;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323909 Balanced ternary representation of A004718, Per N\u00f8rg\u00e5rd's "infinity sequence".
 * @author Gregory Morse
 */
public class A323909 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A323909() {
    super(0, new A004718(), BalancedTernaryCode::encode);
  }
}
