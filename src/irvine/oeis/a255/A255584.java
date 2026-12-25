package irvine.oeis.a255;

import irvine.oeis.DirectSequence;
import irvine.oeis.a033.A033570;
import irvine.oeis.a130.A130800;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A255584 Semiprimes of the form (4*n + 1)*(6*n + 1) = 24*n^2 + 10*n + 1.
 * @author Gregory Morse
 */
public class A255584 extends DirectTransformSequence {
  /** Construct the sequence. */
  public A255584() {
    super(1, DirectSequence.create(new A033570()), new A130800());
  }
}
