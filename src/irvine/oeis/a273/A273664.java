package irvine.oeis.a273;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a003.A003961;

/**
 * A273664 a(n) = A249746(A032766(n)).
 * @author Gregory Morse
 */
public class A273664 extends LambdaSequence {

  private static final A003961 SHIFT = new A003961();

  private static Z term(final long n) {
    // At index n, A032766 is floor(3*n/2). Evaluate the prime-shift
    // formula for A249746 directly, without caching a nested permutation.
    final Z k = Z.valueOf(n).multiply(3).divide2();
    final Z t = SHIFT.a(k.multiply2().subtract(1));
    return t.divide(6).multiply2().add((t.mod(6) - 1) / 4 + 1);
  }

  /** Construct the sequence. */
  public A273664() {
    super(1, A273664::term);
  }
}
