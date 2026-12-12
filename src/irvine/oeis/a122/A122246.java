package irvine.oeis.a122;

import irvine.oeis.a007.A007088;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A122246 a(n) = A007088(A122245(n)).
 * @author Gregory Morse
 */
public class A122246 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A122246() {
    super(new A122245(), new A007088()::a);
  }
}
