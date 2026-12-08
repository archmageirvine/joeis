package irvine.oeis.a292;

import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292254 a(n) = A292253(A163511(n)).
 * @author Gregory Morse
 */
public class A292254 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A292254() {
    this(new A292253());
  }

  private A292254(final A292253 value) {
    super(0, new A163511(), value::a);
  }
}
