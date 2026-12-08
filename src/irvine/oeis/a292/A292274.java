package irvine.oeis.a292;

import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292274 a(n) = A292383(A163511(n)).
 * @author Gregory Morse
 */
public class A292274 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A292274() {
    this(new A292383());
  }

  private A292274(final A292383 value) {
    super(0, new A163511(), value::a);
  }
}
