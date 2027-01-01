package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A190266 Numbers k such that tau(k-1) = (tau(k))^2 = tau(k+1), where tau(k) = A000005(k) (number of divisors of k).
 * @author Gregory Morse
 */
public class A190266 extends FilterSequence {

  /** Construct the sequence. */
  public A190266() {
    super(1, new A000027(), n -> {
      if (n.isOne()) {
        return false;
      }
      final Z d = Functions.SIGMA0.z(n).square();
      return Functions.SIGMA0.z(n.subtract(1)).equals(d) && Functions.SIGMA0.z(n.add(1)).equals(d);
    });
  }
}
