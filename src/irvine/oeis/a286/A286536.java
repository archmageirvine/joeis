package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a276.A276445;
import irvine.oeis.a278.A278222;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286536 a(n) = A278222(A276445(n)).
 * @author Gregory Morse
 */
public class A286536 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286536() {
    super(1, DirectSequence.create(new A278222()), new A276445());
  }
}
