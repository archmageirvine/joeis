package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a325.A325594;

/**
 * A165556
 * @author Gregory Morse
 */
public class A165556 extends LambdaSequence {

  /** Construct the sequence. */
  public A165556() {
    super(1, n -> Z.valueOf(A325594.survivor(n) & 1));
  }
}
