package irvine.oeis.a332;

import irvine.oeis.a005.A005940;
import irvine.oeis.a108.A108548;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A332815 a(n) = A108548(A005940(1+n)).
 * @author Gregory Morse
 */
public class A332815 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A332815() {
    this(new A108548());
  }

  private A332815(final A108548 value) {
    super(0, new A005940(), value::a);
  }
}
