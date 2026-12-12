package irvine.oeis.a122;

import irvine.oeis.a007.A007088;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A122230 a(n) = A007088(A122229(n)).
 * @author Gregory Morse
 */
public class A122230 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A122230() {
    super(new A122229(), new A007088()::a);
  }
}
