package irvine.oeis.a350;

import irvine.oeis.DirectSequence;
import irvine.oeis.a010.A010051;
import irvine.oeis.a339.A339399;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A350866 a(n) = A010051(A339399(n)).
 * @author Gregory Morse
 */
public class A350866 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A350866() {
    super(1, DirectSequence.create(new A010051()), new A339399());
  }
}
