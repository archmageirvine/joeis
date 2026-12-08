package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A323512 a(n) = A079559(A156552(n)).
 * @author Gregory Morse
 */
public class A323512 extends CachedSequence {

  /** Construct the sequence. */
  public A323512() {
    super(1, n -> {
      Z remaining = DoudnaTree.rank(n);
      int before = Integer.MAX_VALUE;
      // Each weight 2^k-1 exceeds the sum of all earlier weights.
      while (!remaining.isZero()) {
        final int k = remaining.add(1).bitLength() - 1;
        if (k >= before) {
          return Z.ZERO;
        }
        remaining = remaining.subtract(Z.ONE.shiftLeft(k).subtract(1));
        before = k;
      }
      return Z.ONE;
    });
  }
}
