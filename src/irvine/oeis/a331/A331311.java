package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331311 a(n) = A331287(n) / A331310(n).
 * @author Gregory Morse
 */
public class A331311 extends LambdaSequence {

  /** Construct the sequence. */
  public A331311() {
    super(1, n -> TekFlip.gcdQuotient(Z.valueOf(n)));
  }
}
