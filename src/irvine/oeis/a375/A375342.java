package irvine.oeis.a375;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A375342 The maximum exponent in the prime factorization of the numbers whose powerful part is a power of a squarefree number that is larger than 1.
 * @author Gregory Morse
 */
public class A375342 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A375342() {
    super(1, new A375142(), n -> Z.valueOf(Jaguar.factor(n).maxExponent()));
  }
}
