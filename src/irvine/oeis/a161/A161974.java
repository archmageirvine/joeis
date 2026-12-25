package irvine.oeis.a161;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A161974 a(n) = number of equalities of the form A010060(n+k) = A010060(n), k=1,2,3.
 * @author Gregory Morse
 */
public class A161974 extends LambdaSequence {

  /** Construct the sequence. */
  public A161974() {
    super(0, n -> Integers.SINGLETON.sum(1, 3, k -> (Long.bitCount(n ^ (n + k)) & 1) == 0 ? Z.ONE : Z.ZERO));
  }
}
