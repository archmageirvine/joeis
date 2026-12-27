package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A106339 Absolute row sums of triangle A106338.
 * @author Gregory Morse
 */
public class A106339 extends RowSumSequence {

  /** Construct the sequence. */
  public A106339() {
    super(0, new SimpleTransformSequence(new A106338(), Z::abs));
  }
}
