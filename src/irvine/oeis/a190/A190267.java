package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A190267 Numbers n such that d(n-1) = d(n+1) = 6, where d(k) is the number of divisors of k (A000005).
 * @author Gregory Morse
 */
public class A190267 extends FilterSequence {

  /** Construct the sequence. */
  public A190267() {
    super(1, new A000027(), n -> {
      if (n.isOne()) {
        return false;
      }
      final Z d = Z.SIX;
      return Functions.SIGMA0.z(n.subtract(1)).equals(d) && Functions.SIGMA0.z(n.add(1)).equals(d);
    });
  }
}
