package irvine.oeis.a292;

import irvine.oeis.a007.A007947;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A292947 a(n) = A007947(A292270(n)).
 * @author Gregory Morse
 */
public class A292947 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A292947() {
    super(0, new A007947(), new A292270());
  }
}
