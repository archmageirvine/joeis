package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.a348.A348746;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354089 Sum of divisors function applied to Pythagorean prime shift: a(n) = sigma(A348746(n)).
 * @author Gregory Morse
 */
public class A354089 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354089() {
    super(1, new A348746(), Functions.SIGMA1::z);
  }
}
