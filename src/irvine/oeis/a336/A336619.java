package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A336619 a(n) = n!/d where d is the maximum divisor of n! with equal prime exponents.
 * @author Gregory Morse
 */
public class A336619 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A336619() {
    super(0, new A336618(), (n, x) -> Functions.FACTORIAL.z(n).divide(x));
  }
}
