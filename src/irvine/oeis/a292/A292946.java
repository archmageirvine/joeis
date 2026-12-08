package irvine.oeis.a292;

import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292946 a(n) = A292945(A163511(n)).
 * @author Gregory Morse
 */
public class A292946 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A292946() {
    this(new A292945());
  }

  private A292946(final A292945 value) {
    super(0, new A163511(), value::a);
  }
}
