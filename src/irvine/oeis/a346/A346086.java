package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.oeis.a226.A226388;

/**
 * A346086 Number of permutations of [2n] such that the GCD of the cycle lengths equals 2.
 * @author Gregory Morse
 */
public class A346086 extends A226388 {

  /** Construct the sequence. */
  public A346086() {
    super(2, k -> (k & 1) == 0 ? Functions.MOBIUS.l(k / 2) : 0);
  }
}
