package irvine.oeis.a344;

import irvine.oeis.a328.A328624;
import irvine.oeis.a342.A342001;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A344761 "Twisted variant" of A342002: a(n) = A342001(A328624(n)) = A342002(A328625(n)).
 * @author Gregory Morse
 */
public class A344761 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A344761() {
    super(0, new A328624(), new A342001()::a);
  }
}
