package irvine.oeis.a347;

import irvine.math.z.Z;

/**
 * A347464 Number of even-length ordered factorizations of n^2 into factors &gt; 1 with alternating product 1.
 * @author Gregory Morse
 */
public class A347464 extends A347048 {

  @Override
  protected Z compute(final int n, final Z[] divisors, final Z[] counts) {
    return count(counts, counts);
  }
}
