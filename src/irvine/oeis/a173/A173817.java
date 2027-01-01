package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.a036.A036262;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A173817 The half of sum of the numbers in the n-th row of Gilbreath's triangle (A036262).
 * @author Gregory Morse
 */
public class A173817 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A173817() {
    super(1, new RowSumSequence(1, new A036262()), Z::divide2);
  }
}
