package irvine.oeis.a273;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a153.A153880;

/**
 * A273665 a(0) = 0; for n &gt;= 1: if n = A153880(k) for some k, then a(n) = 2*a(k), otherwise, n = A273670(h) for some h, and a(n) = 1 + 2*a(h).
 * @author Gregory Morse
 */
public class A273665 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A273665() {
    super(0, new A153880().skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
