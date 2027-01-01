package irvine.oeis.a188;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A188631 Numbers k such that d(k-1) &lt; d(k) &lt; d(k+1) where d(k) is the number of divisors of k.
 * @author Gregory Morse
 */
public class A188631 extends FilterSequence {

  /** Construct the sequence. */
  public A188631() {
    super(1, new A000027().skip(1), k -> {
      final long d = Functions.SIGMA0.l(k);
      return Functions.SIGMA0.l(k.subtract(1)) < d && d < Functions.SIGMA0.l(k.add(1));
    });
  }
}
