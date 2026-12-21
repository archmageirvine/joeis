package irvine.oeis.a278;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.HankelTransformSequence;

/**
 * A278903 Second series of Hankel determinants based on Bell numbers of argument k^2, Bell(k^2).
 * @author Gregory Morse
 */
public class A278903 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A278903() {
    super(0, new LambdaSequence(0, n -> Functions.BELL.z(Z.valueOf(n + 1).square())));
  }
}
