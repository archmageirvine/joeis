package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A186031 Number of Dyck paths of semilength n with a valley (DU) spanning the midpoint.
 * @author Gregory Morse
 */
public class A186031 extends LambdaSequence {

  /** Construct the sequence. */
  public A186031() {
    super(1, n -> Functions.CATALAN.z(n - 1).subtract((n & 1) == 0 ? Z.ZERO : Functions.CATALAN.z((n - 1) / 2).square()));
  }
}
