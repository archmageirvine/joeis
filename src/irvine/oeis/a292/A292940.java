package irvine.oeis.a292;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A292940 Odd numbers k for which A292270((k-1)/2) is a square larger than one.
 * @author Gregory Morse
 */
public class A292940 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A292940() {
    super(new FilterPositionSequence(1, 0, new A292270(), v -> v.isSquare() && !v.isOne()), k -> k.multiply2().add(1));
  }
}
