package irvine.oeis.a179;

import irvine.oeis.CatalanTreeHeight;
import irvine.oeis.a080.A080069;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179840 a(n) = A179751(A080068(n)).
 * @author Gregory Morse
 */
public class A179840 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179840() {
    super(1, new A080069().skip(), CatalanTreeHeight::binary);
  }
}
