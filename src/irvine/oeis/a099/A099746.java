package irvine.oeis.a099;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A099746 Primes arising in A099744.
 * @author Gregory Morse
 */
public class A099746 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A099746() {
    super(1, new A099744(), v -> Z.TEN.pow(Functions.DIGIT_LENGTH.i(v) + 3).add(v.multiply(100)).add(1));
  }
}
