package irvine.oeis.a355;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A355037 a(n) is the product of the digits of n in primorial base.
 * @author Gregory Morse
 */
public class A355037 extends LambdaSequence {

  /** Construct the sequence. */
  public A355037() {
    super(0, n -> PrimorialDigits.digits(Z.valueOf(n)).stream().reduce(Z.ONE, Z::multiply));
  }
}
