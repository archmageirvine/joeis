package irvine.oeis.a238;

import irvine.math.z.Binomial;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A238891 Largest squarefree number in row n of Pascal's triangle.
 * @author Gregory Morse
 */
public class A238891 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A238891() {
    super(0, new A238892(), (n, k) -> Binomial.binomial(n, k.intValueExact()));
  }
}
