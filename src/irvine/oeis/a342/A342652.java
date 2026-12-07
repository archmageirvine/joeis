package irvine.oeis.a342;

import irvine.oeis.DirectSequence;
import irvine.oeis.a156.A156552;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A342652 a(n) = A331410(A156552(n)).
 * @author Gregory Morse
 */
public class A342652 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A342652() {
    super(2, DirectSequence.create(new A331410()), new A156552());
  }
}
