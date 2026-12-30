package irvine.oeis.a356;

import irvine.math.function.Functions;

/**
 * A356903 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number not occurring earlier such that a(n) is coprime to the previous tau(a(n)) terms.
 * @author Gregory Morse
 */
public class A356903 extends A356850 {

  @Override
  protected int statistic(final int k) {
    return Functions.TAU.i(k);
  }
}
