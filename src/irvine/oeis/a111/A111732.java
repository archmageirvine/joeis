package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a013.A013929;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A111732 Sum of the squares of the first n nonsquarefree numbers (A013929).
 * @author Gregory Morse
 */
public class A111732 extends PrependSequence {

  /** Construct the sequence. */
  public A111732() {
    super(0, new PartialSumSequence(new SimpleTransformSequence(new A013929(), Z::square)), 0);
  }
}
