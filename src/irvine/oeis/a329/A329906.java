package irvine.oeis.a329;

import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A329906 a(0) = 1; a(1) = 2; after which a(2n) = A329898(a(n)), a(2n+1) = A330683(a(n)).
 * @author Gregory Morse
 */
public class A329906 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A329906() {
    super(0, new A163511(), new A329901()::a);
  }
}
