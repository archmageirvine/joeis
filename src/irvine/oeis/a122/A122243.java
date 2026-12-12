package irvine.oeis.a122;

import irvine.oeis.a007.A007088;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A122243 a(n) = A007088(A122242(n)).
 * @author Gregory Morse
 */
public class A122243 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A122243() {
    super(new A122242(), new A007088()::a);
  }
}
