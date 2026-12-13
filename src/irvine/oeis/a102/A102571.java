package irvine.oeis.a102;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A102571 a(n) = A102569(A102569(n)).
 * @author Gregory Morse
 */
public class A102571 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A102571() {
    super(new A102569(), DirectSequence.create(new A102569())::a);
  }
}
