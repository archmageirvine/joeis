package irvine.oeis.a334;

import irvine.oeis.a122.A122111;
import irvine.oeis.a331.A331410;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A334108 a(n) = A331410(A122111(n)).
 * @author Gregory Morse
 */
public class A334108 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A334108() {
    super(1, new A331410(), new A122111());
  }
}
