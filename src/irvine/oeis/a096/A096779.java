package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.base.GreedyDigitAvoidance;

/**
 * A096779 Smallest positive integer not occurring earlier having no common digits with n in its decimal representation.
 * @author Gregory Morse
 */
public class A096779 extends GreedyDigitAvoidance {

  @Override
  protected int forbidden(final int n, final Z older, final Z last) {
    return Functions.SYNDROME.i(n);
  }
}
