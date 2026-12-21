package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A290825 Least base-3 digit of n.
 * @author Gregory Morse
 */
public class A290825 extends LambdaSequence {

  /** Construct the sequence. */
  public A290825() {
    super(0, n -> Functions.DIGIT_MIN.z(3, Z.valueOf(n)));
  }
}
