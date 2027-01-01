package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A368088 Index of smallest pentagonal number with n digits.
 * @author Gregory Morse
 */
public class A368088 extends LambdaSequence {

  /** Construct the sequence. */
  public A368088() {
    super(1, n -> Z.TEN.pow(n - 1).multiply(24).subtract(23).sqrt().add(1).divide(6).add(1));
  }
}
