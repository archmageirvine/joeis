package irvine.oeis.a366;

import irvine.oeis.a323.A323909;
import irvine.oeis.transform.BalancedTernaryArithmetic;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366794 Binary encoding of the twos (-1's) in the balanced ternary representation of Per N\u00f8rg\u00e5rd's "infinity sequence".
 * @author Gregory Morse
 */
public class A366794 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366794() {
    super(0, new A323909(), n -> BalancedTernaryArithmetic.mask(n, 2));
  }
}
