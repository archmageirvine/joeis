package irvine.oeis.a292;

import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292271 a(n) = A292385(A163511(n)).
 * @author Gregory Morse
 */
public class A292271 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A292271() {
    this(new A292385());
  }

  private A292271(final A292385 value) {
    super(0, new A163511(), value::a);
  }
}
