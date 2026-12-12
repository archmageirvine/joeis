package irvine.oeis.a163;

import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163917
 * @author Gregory Morse
 */
public class A163917 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163917() {
    super(0, new A163355(), new A163907());
  }
}
