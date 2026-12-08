package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A269385 Tree of Ludic sieve, mirrored: a(0) = 1, a(1) = 2; after which, a(2n) = 2*a(n), a(2n+1) = A269379(a(n)).
 * @author Gregory Morse
 */
public class A269385 extends LambdaSequence {

  /** Construct the sequence. */
  public A269385() {
    this(new LudicSieve());
  }

  private A269385(final LudicSieve sieve) {
    super(0, n -> {
      if (n == 0) {
        return Z.ONE;
      }
      Z node = Z.TWO;
      for (long bit = Long.highestOneBit(n) >>> 1; bit != 0; bit >>>= 1) {
        node = ((n & bit) == 0 ? 0 : 1) == 0 ? node.multiply2() : sieve.shift(node, 1);
      }
      return node;
    });
  }
}
