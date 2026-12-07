package irvine.oeis.a366;

import irvine.oeis.DirectSequence;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A366788 a(n) = A366388(A163511(n)).
 * @author Gregory Morse
 */
public class A366788 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A366788() {
    super(0, DirectSequence.create(new A366388()), new A163511());
  }
}
