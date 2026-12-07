package irvine.oeis.a381;

import irvine.oeis.DirectSequence;
import irvine.oeis.a379.A379342;
import irvine.oeis.a380.A380200;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A381663 a(n) = A379342(A380200(n)).
 * @author Gregory Morse
 */
public class A381663 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A381663() {
    super(1, DirectSequence.create(new A379342()), new A380200());
  }
}
