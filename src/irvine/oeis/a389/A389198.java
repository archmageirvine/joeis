package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389198 Sum of unitary divisors of the numbers satisfying Euler's condition for odd perfect numbers: a(n) = A034448(A228058(n)).
 * @author Gregory Morse
 */
public class A389198 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389198() {
    super(1, new A228058(), Functions.USIGMA1::z);
  }
}
