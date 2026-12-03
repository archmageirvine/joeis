package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A140267 Nonnegative integers in balanced ternary representation (with 2 standing for -1 digit).
 * @author Gregory Morse
 */
public class A140267 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A140267() {
    super(0, new A001477(), n -> new Z(BalancedTernaryCode.encode(n).toString(3)));
  }
}
