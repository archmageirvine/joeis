package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331309 a(n) = A000005(A225546(n)), where A000005 gives the number of divisors of n.
 * @author Gregory Morse
 */
public class A331309 extends LambdaSequence {

  /** Construct the sequence. */
  public A331309() {
    super(1, n -> TekFlip.divisorCount(Z.valueOf(n)));
  }
}
