package irvine.oeis.a351;

import irvine.oeis.DirectSequence;
import irvine.oeis.a342.A342002;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A351952 a(n) = A351950(n) / A351577(n).
 * @author Gregory Morse
 */
public class A351952 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A351952() {
    super(0, DirectSequence.create(new A342002()), new A351576());
  }
}
