package irvine.oeis.a278;

import irvine.oeis.a255.A255056;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278532 a(n) = A278219(A255056(n)).
 * @author Gregory Morse
 */
public class A278532 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278532() {
    super(0, new A278219(), new A255056());
  }
}
