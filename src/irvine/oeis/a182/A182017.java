package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A182017 Row square-sums of triangle A182013.
 * @author Gregory Morse
 */
public class A182017 extends RowSumSequence {

  /** Construct the sequence. */
  public A182017() {
    super(0, new SimpleTransformSequence(new A182013(), Z::square));
  }
}
