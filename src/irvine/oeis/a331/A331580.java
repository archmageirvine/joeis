package irvine.oeis.a331;

import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331580
 * @author Gregory Morse
 */
public class A331580 extends LambdaSequence {

  /** Construct the sequence. */
  public A331580() {
    super(1, n -> FactorUtils.signatureToZ(FactorUtils.primeSignature(Z.valueOf(n))));
  }
}
