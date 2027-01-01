package irvine.oeis.a188;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A188598 Numbers k such that d(k-1) &gt; d(k) &gt; d(k+1) where d(k) is the number of divisors of k.
 * @author Gregory Morse
 */
public class A188598 extends FilterSequence {

  /** Construct the sequence. */
  public A188598() {
    super(1, new A000027().skip(1), k -> {
      final long d = Functions.SIGMA0.l(k);
      return Functions.SIGMA0.l(k.subtract(1)) > d && d > Functions.SIGMA0.l(k.add(1));
    });
  }
}
