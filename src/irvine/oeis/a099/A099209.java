package irvine.oeis.a099;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A099209 A099208(A099208(n)).
 * @author Gregory Morse
 */
public class A099209 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A099209() {
    super(1, DirectSequence.create(new A099208()), new A099208());
  }
}
