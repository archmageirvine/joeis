package irvine.oeis.a255;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A255055 Greatest inverse of A255072; a(n) = largest k such that A255072(k) = n.
 * @author Gregory Morse
 */
public class A255055 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A255055() {
    super(0, new PartialSumSequence(new A255054()), k -> k.subtract(1));
  }
}
