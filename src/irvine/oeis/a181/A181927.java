package irvine.oeis.a181;

import irvine.math.z.Z;
import irvine.oeis.a010.A010048;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A181927 Row square-sums of Fibonomial triangle A010048.
 * @author Gregory Morse
 */
public class A181927 extends RowSumSequence {

  /** Construct the sequence. */
  public A181927() {
    super(new SimpleTransformSequence(new A010048(), Z::square));
  }
}
