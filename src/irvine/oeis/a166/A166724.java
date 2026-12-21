package irvine.oeis.a166;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A166724 a(n) = PrimePi(A166546(n)).
 * @author Gregory Morse
 */
public class A166724 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A166724() {
    super(1, new A166546(), Functions.PRIME_PI::z);
  }
}
