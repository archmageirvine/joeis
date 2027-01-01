package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A245080 Numbers such that omega(a(n)) is a proper divisor of bigomega(a(n)).
 * @author Gregory Morse
 */
public class A245080 extends FilterSequence {

  /** Construct the sequence. */
  public A245080() {
    super(1, new A000027(), n -> {
      final int k = Functions.OMEGA.i(n);
      final int m = Functions.BIG_OMEGA.i(n);
      return k < m && m % k == 0;
    });
  }
}
