package irvine.oeis.a351;

import irvine.oeis.DirectSequence;
import irvine.oeis.a353.A353577;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A351954 Arithmetic derivative without its inherited divisor applied to the prime shadow of the factorial base exp-function: a(n) = A342001(A181819(A276076(n))).
 * exp-function: a(n) = A342001(A181819(A276076(n))).
 * @author Gregory Morse
 */
public class A351954 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A351954() {
    super(0, DirectSequence.create(new A353577()), new A351576());
  }
}
