package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;

/**
 * A372657 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, the Fibonacci numbers that appear in the Zeckendorf representation of n are not missing from the dual Zeckendorf representation of a(n).
 * @author Gregory Morse
 */
public class A372657 extends A372654 {

  @Override
  protected long forbidden(final int n, final int last) {
    return Zeckendorf.encode(Z.valueOf(n)).longValueExact();
  }
}
