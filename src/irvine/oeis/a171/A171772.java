package irvine.oeis.a171;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A171772 Number of steps needed to reach a prime when the map S(n)+M(n) is applied to n, or -1 if a prime is never reached. Here S(n) and M(N) mean the sum and the product of the digits of n in base 10.
 * @author Gregory Morse
 */
public class A171772 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Set<Z> seen = new HashSet<>();
    Z v = Z.valueOf(++mN);
    while (!v.isProbablePrime()) {
      if (!seen.add(v)) {
        return Z.NEG_ONE;
      }
      v = Functions.DIGIT_SUM.z(v).add(Functions.DIGIT_PRODUCT.z(v));
    }
    return Z.valueOf(seen.size());
  }
}
