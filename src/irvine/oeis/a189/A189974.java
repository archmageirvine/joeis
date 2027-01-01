package irvine.oeis.a189;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A189974 Numbers m such that d(m-1) = d(m+1) = 4, where d(k) is the number of divisors of k (A000005).
 * @author Gregory Morse
 */
public class A189974 extends FilterSequence {

  /** Construct the sequence. */
  public A189974() {
    super(1, new A000027(), n -> {
      if (n.isOne()) {
        return false;
      }
      final Z d = Z.FOUR;
      return Functions.SIGMA0.z(n.subtract(1)).equals(d) && Functions.SIGMA0.z(n.add(1)).equals(d);
    });
  }
}
