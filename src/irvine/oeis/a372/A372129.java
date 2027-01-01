package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.recur.GreedyDisjointBits;

/**
 * A372129 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, the binary expansions of a(n), a(2*n+1) and a(2*n+2) have distinct 1's.
 * @author Gregory Morse
 */
public class A372129 extends GreedyDisjointBits {

  /** Construct the sequence. */
  public A372129() {
    super(0, 0);
  }

  @Override
  protected Z forbidden(final int n) {
    if (n == 0) {
      return Z.ZERO;
    }
    final Z parent = term((n - 1) / 2);
    return (n & 1) == 0 ? parent.or(term(n - 1)) : parent;
  }
}
