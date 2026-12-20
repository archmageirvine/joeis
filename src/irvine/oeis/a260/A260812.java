package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A260812 a(n) is the number of edges in a rooted 2-ary tree built from the binary representation of n: each vertex at level i (i=0,...,floor(log_2(n))) has two children if the i-th most significant bit is 1 and one child if the i-th bit is 0.
 * @author Georg Fischer
 */
public class A260812 extends CachedSequence {

  // a(0) = 1, a(1) = 2, a(2*n) = 2^A000120(2*n) + a(n), a(2*n+1) = 2^A000120(2*n+1) + a(n).

  /** Construct the sequence. */
  public A260812() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    } else if (n == 1) {
      return Z.TWO;
    }
    return Z.ONE.shiftLeft(Long.bitCount(n)).add(a(n >> 1));
  }
}
