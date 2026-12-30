package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088696 Triangle read by rows, giving number of partial quotients in continued fraction representation of terms in the left branch of the infinite Stern-Brocot tree.
 * @author Gregory Morse
 */
public class A088696 extends LambdaSequence {

  /** Construct the sequence. */
  public A088696() {
    super(1, n -> {
      final long k = n - Long.highestOneBit(n);
      return Z.valueOf(1 + Long.bitCount(k ^ (k >>> 1)));
    });
  }
}
