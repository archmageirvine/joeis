package irvine.oeis.a380;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a358.A358672;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A380524 a(n) = 1 if n is a squarefree and for all factorizations of n as x*y, the sum (x * y') + (x' * y) is carryfree when the addition is done in the primorial base, otherwise 0. Here u' stands for A003415(u), the arithmetic derivative of u.
 * carryfree when the addition is done in the primorial base, otherwise 0. Here u' stands for A003415(u), the
 * arithmetic derivative of u.
 * @author Gregory Morse
 */
public class A380524 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A380524() {
    super(1, new A358672(), (n, v) -> Predicates.SQUARE_FREE.is(n) ? v : Z.ZERO);
  }
}
