package irvine.oeis.a332;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000720;
import irvine.oeis.a108.A108546;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A332807 a(n) = A000720(A108546(n)).
 * @author Gregory Morse
 */
public class A332807 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A332807() {
    super(1, DirectSequence.create(new A000720()), new A108546());
  }
}
