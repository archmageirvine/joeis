package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331288 a(n) = min(n, A225546(n)).
 * @author Gregory Morse
 */
public class A331288 extends LambdaSequence {

  /** Construct the sequence. */
  public A331288() {
    super(1, n -> TekFlip.minimum(Z.valueOf(n)));
  }
}
