package irvine.oeis.a338;

import irvine.math.function.Functions;

/**
 * A338919 Square array of distinct positive integers T(n, k), n &gt; 0, k &gt; 0, read by antidiagonals upwards, filled the greedy way such that for any n &gt; 0 and k &gt; 0, T(n, k) is divisible by n and by k.
 * @author Gregory Morse
 */
public class A338919 extends A338918 {

  @Override
  protected int choose(final int n, final int k) {
    return leastUnusedMultiple(Functions.LCM.i(n, k));
  }
}
