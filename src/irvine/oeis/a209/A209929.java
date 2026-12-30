package irvine.oeis.a209;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A209929 Smallest digit of all divisors of n.
 * @author Gregory Morse
 */
public class A209929 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A209929() {
    super(1, Z.ONE, Z::min, (n, d) -> Functions.DIGIT_MIN.z(d));
  }
}
