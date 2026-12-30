package irvine.oeis.a344;

import irvine.oeis.a328.A328627;
import irvine.oeis.a342.A342001;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A344762 "Twisted variant" of A342002: a(n) = A342001(A328627(n)) = A342002(A328626(n)).
 * @author Gregory Morse
 */
public class A344762 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A344762() {
    super(0, new A328627(), new A342001()::a);
  }
}
