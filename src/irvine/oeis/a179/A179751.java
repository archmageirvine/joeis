package irvine.oeis.a179;

import irvine.oeis.CatalanTreeHeight;
import irvine.oeis.a014.A014486;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179751 Maximum depth/height of binary trees encoded by A014486.
 * @author Gregory Morse
 */
public class A179751 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179751() {
    super(new A014486(), CatalanTreeHeight::binary);
  }
}
