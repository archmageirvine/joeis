package irvine.oeis.a096;

import irvine.oeis.DirectSequence;
import irvine.oeis.a075.A075383;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A096781 a(n) = A075383(A075383(n)).
 * @author Gregory Morse
 */
public class A096781 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A096781() {
    super(1, DirectSequence.create(new A075383()), new A075383());
  }
}
