package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A166409 Odd numbers corresponding to the positions of zeros in A166406.
 * @author Gregory Morse
 */
public class A166409 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A166409() {
    super(1, 0, new A166406(), 0);
  }

  @Override
  public Z next() {
    return super.next().multiply2().add(1);
  }
}
