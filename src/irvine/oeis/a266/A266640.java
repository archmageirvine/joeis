package irvine.oeis.a266;

import irvine.oeis.DirectSequence;
import irvine.oeis.a054.A054429;
import irvine.oeis.a265.A265754;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266640 Reversed reduced frequency counts for A004001: a(n) = A265754(A054429(n)).
 * @author Gregory Morse
 */
public class A266640 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A266640() {
    super(1, new A054429(), DirectSequence.create(new A265754())::a);
  }
}
