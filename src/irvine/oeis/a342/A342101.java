package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A342101 Remove middle term and append, starting with [1, 2, 3].
 * @author Gregory Morse
 */
public class A342101 extends LambdaSequence {

  private static Z term(final long n) {
    long k = n;
    while (k > 3) {
      final long len = Long.highestOneBit(k - 2) + 1;
      k -= len;
      if (k > len / 2) {
        ++k;
      }
    }
    return Z.valueOf(k);
  }

  /** Construct the sequence. */
  public A342101() {
    super(1, A342101::term);
  }
}
