package irvine.oeis.a199;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A199696 Products of distinct terms in n-th row of the triangle in A199333.
 * @author Gregory Morse
 */
public class A199696 extends Sequence0 {

  private final A199333 mTriangle = new A199333();
  private int mN = -1;

  @Override
  public Z next() {
    final Set<Z> seen = new HashSet<>();
    Z prod = Z.ONE;
    ++mN;
    for (int k = 0; k <= mN; ++k) {
      final Z t = mTriangle.next();
      if (seen.add(t)) {
        prod = prod.multiply(t);
      }
    }
    return prod;
  }
}
