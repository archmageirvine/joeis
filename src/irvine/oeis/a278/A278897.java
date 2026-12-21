package irvine.oeis.a278;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.HankelTransformSequence;

/**
 * A278897 First series of Hankel determinants based on Bell numbers of argument k^2, Bell(k^2).
 * @author Gregory Morse
 */
public class A278897 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A278897() {
    super(0, new LambdaSequence(0, n -> Functions.BELL.z(Z.valueOf(n).square())));
  }
}
