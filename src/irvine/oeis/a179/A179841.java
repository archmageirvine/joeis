package irvine.oeis.a179;

import irvine.oeis.CatalanTreeHeight;
import irvine.oeis.a122.A122242;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179841 a(n) = A179751(A122241(n)).
 * @author Gregory Morse
 */
public class A179841 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179841() {
    super(1, new A122242(), CatalanTreeHeight::binary);
  }
}
