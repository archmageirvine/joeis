package irvine.oeis.a179;

import irvine.oeis.CatalanTreeHeight;
import irvine.oeis.a122.A122245;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179846 a(n) = A179752(A122244(n)).
 * @author Gregory Morse
 */
public class A179846 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179846() {
    super(1, new A122245(), CatalanTreeHeight::ordered);
  }
}
