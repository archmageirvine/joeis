package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A175304 A positive integer n is included if d(n+d(n)) = d(n), where d(n) is the number of divisors of n.
 * @author Gregory Morse
 */
public class A175304 extends FilterSequence {

  /** Construct the sequence. */
  public A175304() {
    super(1, new A000027(), n -> {
      final Z tau = Functions.SIGMA0.z(n);
      return Functions.SIGMA0.z(n.add(tau)).equals(tau);
    });
  }
}
