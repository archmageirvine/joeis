package irvine.oeis.a381;

import irvine.oeis.DirectSequence;
import irvine.oeis.a379.A379342;
import irvine.oeis.a380.A380200;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A381664 a(n) = A380200(A379342(n)).
 * @author Gregory Morse
 */
public class A381664 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A381664() {
    super(1, DirectSequence.create(new A380200()), new A379342());
  }
}
