package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A265896 Inverse permutation to A265895: a(n) = A265346(A263273(n)).
 * @author Gregory Morse
 */
public class A265896 extends LambdaSequence {

  /** Construct the sequence. */
  public A265896() {
    super(1, n -> A265346.rank(Z.valueOf(n), false));
  }
}
