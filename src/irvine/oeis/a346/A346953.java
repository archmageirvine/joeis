package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A346953 a(n) is the number of divisors of A346950(n) ending with 3.
 * @author Gregory Morse
 */
public class A346953 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A346953() {
    super(1, new A346950(), v -> Z.valueOf(A346950.countDivisors(v)));
  }
}
