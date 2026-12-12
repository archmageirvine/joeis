package irvine.oeis.a179;

import irvine.oeis.CatalanTreeHeight;
import irvine.oeis.a122.A122242;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179845 a(n) = A179752(A122241(n)).
 * @author Gregory Morse
 */
public class A179845 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179845() {
    super(1, new A122242(), CatalanTreeHeight::ordered);
  }
}
