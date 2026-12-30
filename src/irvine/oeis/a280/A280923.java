package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280923 Degree of O(n,C), the orthogonal group, as an algebraic variety.
 * @author Gregory Morse
 */
public class A280923 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A280923() {
    super(2, new A280921(), Z::multiply2);
  }
}
