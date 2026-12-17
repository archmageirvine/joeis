package irvine.oeis.a114;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A114484 Number of decimal digits in Fermat(10^n).
 * @author Georg Fischer, Gregory Morse
 */
public class A114484 extends LambdaSequence {

  /** Construct the sequence. */
  public A114484() {
    super(0, n -> CR.LOG2.divide(CR.LOG10).multiply(Z.ONE.shiftLeft(Z.TEN.pow(n).longValueExact())).floor().add(1));
  }
}
