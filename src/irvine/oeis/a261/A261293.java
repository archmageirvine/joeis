package irvine.oeis.a261;

import irvine.oeis.DirectSequence;
import irvine.oeis.a065.A065649;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A261293 a(n) = A065649(A065649(n)).
 * @author Gregory Morse
 */
public class A261293 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A261293() {
    // A065649 overrides next(), but inherits a() from the digit sequence.
    super(0, DirectSequence.forceCreate(0, new A065649()), new A065649());
  }
}
