package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A360074 a(n) is the greatest divisor of n divisible by the sum of its own digits.
 * @author Gregory Morse
 */
public class A360074 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A360074() {
    super(1, Z.ONE, Z::max, (n, d) -> d.mod(Functions.DIGIT_SUM.z(d)).isZero() ? d : Z.ONE);
  }
}
