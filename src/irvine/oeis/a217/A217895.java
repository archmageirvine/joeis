package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A217895 Sum of d/Gpf(d) for all divisors d of n, with Gpf(d) the greatest prime factor of d.
 * @author Gregory Morse
 */
public class A217895 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A217895() {
    super(1, Z.ZERO, Z::add, (n, d) -> d.divide(Functions.GPF.z(d)));
  }
}
