package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A340401 For any number n &gt;= 0 with binary expansion Sum_{k = 0..w} b(k)*2^k, a(n) = (b(0)*A340399(0)) XOR ... XOR (b(w)*A340399(w)) (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A340401 extends LambdaSequence {

  protected A340401(final DirectSequence basis) {
    super(0, n -> {
      Z sum = Z.ZERO;
      for (long m = n; m != 0; m &= m - 1) {
        sum = sum.xor(basis.a(Long.numberOfTrailingZeros(m)));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A340401() {
    this(DirectSequence.create(new A340399()));
  }
}
