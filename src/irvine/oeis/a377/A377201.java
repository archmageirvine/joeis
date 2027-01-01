package irvine.oeis.a377;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A377201 Numbers k such that d(k)^k == d(k) (mod k), where d(k) = A000005(k) is the number of divisors of k.
 * @author Gregory Morse
 */
public class A377201 extends FilterSequence {

  /** Construct the sequence. */
  public A377201() {
    super(1, new A000027(), n -> {
      final Z d = Functions.SIGMA0.z(n);
      return d.modPow(n, n).equals(d.mod(n));
    });
  }
}
