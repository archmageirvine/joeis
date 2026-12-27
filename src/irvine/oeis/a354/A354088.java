package irvine.oeis.a354;

import irvine.oeis.a348.A348747;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A354088 Sum of divisors function conjugated by Pythagorean prime shift: a(n) = A348747(sigma(A348746(n))).
 * @author Gregory Morse
 */
public class A354088 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A354088() {
    super(1, new A348747(), new A354089());
  }
}
