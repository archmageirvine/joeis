package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.oeis.a069.A069661;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A300186 Largest digit sum among all n-digit primes.
 * @author Gregory Morse
 */
public class A300186 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A300186() {
    super(1, new A069661(), k -> Functions.DIGIT_SUM.z(k));
  }
}
