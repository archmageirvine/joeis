package irvine.oeis.a392;

import irvine.math.function.Functions;
import irvine.oeis.a143.A143293;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A392616 a(n) is the least k&gt;=1 such that A143293(n)+k is prime, where A143293 give the partial sums of primorial numbers.
 * @author Gregory Morse
 */
public class A392616 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A392616() {
    super(0, new A143293(), v -> Functions.NEXT_PRIME.z(v).subtract(v));
  }
}
