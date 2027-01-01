package irvine.oeis.a107;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A107586 Powers of e^(1/e) rounded up.
 * @author Gregory Morse
 */
public class A107586 extends LambdaSequence {

  /** Construct the sequence. */
  public A107586() {
    super(0, n -> n == 0 ? Z.ONE : CR.valueOf(n).divide(CR.E).exp().ceil());
  }
}
