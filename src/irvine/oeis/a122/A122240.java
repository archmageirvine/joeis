package irvine.oeis.a122;

import irvine.oeis.a007.A007088;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A122240 a(n) = A007088(A122239(n)).
 * @author Gregory Morse
 */
public class A122240 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A122240() {
    super(1, new A007088(), new A122239());
  }
}
