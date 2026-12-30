package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A104032 Unsigned row sums of triangle A104030, which is the matrix inverse of the triangle of pairwise sums of trinomial coefficients.
 * @author Gregory Morse
 */
public class A104032 extends RowSumSequence {

  /** Construct the sequence. */
  public A104032() {
    super(0, new SimpleTransformSequence(new A104030(), Z::abs));
  }
}
