package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A260577 Numbers n for which d(n+d(n)) &lt; d(n), where d(n) is the number of divisors of n.
 * @author Gregory Morse
 */
public class A260577 extends FilterSequence {

  /** Construct the sequence. */
  public A260577() {
    super(1, new A000027(), n -> {
      final Z tau = Functions.SIGMA0.z(n);
      return Functions.SIGMA0.z(n.add(tau)).compareTo(tau) < 0;
    });
  }
}
