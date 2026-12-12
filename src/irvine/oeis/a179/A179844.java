package irvine.oeis.a179;

import irvine.oeis.CatalanTreeHeight;
import irvine.oeis.a080.A080069;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179844 a(n) = A179752(A080068(n)).
 * @author Gregory Morse
 */
public class A179844 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179844() {
    super(1, new A080069().skip(), CatalanTreeHeight::ordered);
  }
}
