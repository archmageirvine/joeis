package irvine.oeis.a278;

import irvine.oeis.a219.A219666;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278534 a(n) = A278236(A219666(n)).
 * @author Gregory Morse
 */
public class A278534 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278534() {
    super(0, new A278236(), new A219666());
  }
}
