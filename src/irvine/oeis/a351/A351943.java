package irvine.oeis.a351;

import irvine.oeis.DirectSequence;
import irvine.oeis.a069.A069359;
import irvine.oeis.a181.A181819;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A351943 a(n) = A069359(A181819(n)).
 * @author Gregory Morse
 */
public class A351943 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A351943() {
    super(1, DirectSequence.create(new A069359()), new A181819());
  }
}
