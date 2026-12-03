package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A140268 a(n) = negative integer -n presented in balanced ternary system.
 * @author Gregory Morse
 */
public class A140268 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A140268() {
    super(1, new A000027(), n -> new Z(BalancedTernaryCode.encode(n.negate()).toString(3)));
  }
}
