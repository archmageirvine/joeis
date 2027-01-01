package irvine.oeis.a348;

import irvine.math.function.Functions;
import irvine.oeis.DivisorSumFilter;

/**
 * A348274 Noninfinitary abundant numbers: numbers k such that A348271(k) &gt; k.
 * @author Gregory Morse
 */
public class A348274 extends DivisorSumFilter {

  /** Construct the sequence. */
  public A348274() {
    super(Type.ORDINARY, 1);
  }

  @Override
  protected boolean accept(final long n, final long sum) {
    return sum > 2 * n && sum - Functions.INFINITARY_SIGMA1.l(n) > 2 * n;
  }
}
