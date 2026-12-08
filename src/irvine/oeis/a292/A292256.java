package irvine.oeis.a292;

import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292256 a(n) = A292255(A163511(n)).
 * @author Gregory Morse
 */
public class A292256 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A292256() {
    this(new A292255());
  }

  private A292256(final A292255 value) {
    super(0, new A163511(), value::a);
  }
}
