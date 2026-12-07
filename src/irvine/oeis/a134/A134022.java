package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A134022 Number of negative trits in balanced ternary representation of n.
 * @author Gregory Morse
 */
public class A134022 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A134022() {
    super(0, new A001477(), n -> Z.valueOf(ZUtils.digitCounts(BalancedTernaryCode.encode(n), 3)[2]));
  }
}
