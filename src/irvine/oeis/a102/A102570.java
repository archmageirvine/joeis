package irvine.oeis.a102;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A102570 a(n) = A102568(A102568(n)).
 * @author Gregory Morse
 */
public class A102570 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A102570() {
    super(new A102568(), DirectSequence.create(new A102568())::a);
  }
}
