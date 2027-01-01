package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A136594 Unsigned row sums of triangle A136590.
 * @author Gregory Morse
 */
public class A136594 extends RowSumSequence {

  /** Construct the sequence. */
  public A136594() {
    super(0, new SimpleTransformSequence(0, new A136590(), Z::abs));
  }
}
