package irvine.oeis.a179;

import irvine.oeis.CatalanTreeHeight;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179843 a(n) = A179751(A179756(n)).
 * @author Gregory Morse
 */
public class A179843 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179843() {
    super(1, new A179757(), CatalanTreeHeight::binary);
  }
}
