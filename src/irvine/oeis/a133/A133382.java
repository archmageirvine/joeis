package irvine.oeis.a133;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000142;

/**
 * A133382 Numbers n such that gcd( n!-1, 2^n-1 ) is neither 1 nor 2n+1.
 * @author Georg Fischer
 */
public class A133382 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A133382() {
    super(1, 0, new A000142(), (k, f) -> {
      final Z g = f.subtract(1).gcd(Z.ONE.shiftLeft(k).subtract(1));
      return k > 0 && !g.isOne() && !g.equals(Z.valueOf(2L * k + 1));
    });
  }
}
