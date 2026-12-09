package irvine.oeis.a254;

import irvine.oeis.a010.A010060;
import irvine.oeis.a255.A255056;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A254114 a(n) = A010060(A255056(n)).
 * @author Gregory Morse
 */
public class A254114 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A254114() {
    super(0, new A010060(), new A255056());
  }
}
