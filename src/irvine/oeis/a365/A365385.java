package irvine.oeis.a365;

import irvine.oeis.DirectSequence;
import irvine.oeis.a163.A163511;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A365385 a(n) = A331410(A163511(n)).
 * @author Gregory Morse
 */
public class A365385 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A365385() {
    super(0, DirectSequence.create(new A331410()), new A163511());
  }
}
