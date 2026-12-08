package irvine.oeis.a292;

import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292942 a(n) = A292941(A163511(n)).
 * @author Gregory Morse
 */
public class A292942 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A292942() {
    this(new A292941());
  }

  private A292942(final A292941 value) {
    super(0, new A163511(), value::a);
  }
}
