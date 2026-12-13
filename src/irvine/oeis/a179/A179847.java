package irvine.oeis.a179;

import irvine.oeis.CatalanTreeHeight;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179847 a(n) = A179752(A179756(n)).
 * @author Gregory Morse
 */
public class A179847 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179847() {
    super(1, new A179757(), CatalanTreeHeight::ordered);
  }
}
