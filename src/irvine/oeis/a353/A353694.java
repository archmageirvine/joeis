package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A353694
 * @author Gregory Morse
 */
public class A353694 extends LambdaSequence {

  /** Construct the sequence. */
  public A353694() {
    super(1, n -> A353693.multiplier(Z.valueOf(n)).multiply(n));
  }
}
