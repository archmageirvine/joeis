package irvine.oeis.a246;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A246359 Maximum digit in the factorial base expansion of n (A007623).
 * @author Gregory Morse
 */
public class A246359 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A246359() {
    super(0, new A001477(), n -> ZUtils.factorialBaseList(n).stream().max(Z::compareTo).orElse(Z.ZERO));
  }
}
