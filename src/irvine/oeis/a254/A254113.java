package irvine.oeis.a254;

import irvine.oeis.a010.A010059;
import irvine.oeis.a255.A255056;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A254113 a(n) = A010059(A255056(n)).
 * @author Gregory Morse
 */
public class A254113 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A254113() {
    super(0, new A010059(), new A255056());
  }
}
