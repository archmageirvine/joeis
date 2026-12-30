package irvine.oeis.a055;

import irvine.math.cr.CR;

/**
 * A055442 Distribution of first digit of mantissa following Benford's law, using largest remainder method with Droop quotas.
 * @author Gregory Morse
 */
public class A055442 extends A055440 {

  @Override
  protected CR priority(final long n, final CR p, final long count) {
    return p.multiply(n + 1).subtract(count);
  }
}
