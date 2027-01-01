package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a002.A002193;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A111054 Sum of squares of digits of decimal expansion of square root of 2.
 * @author Gregory Morse
 */
public class A111054 extends PartialSumSequence {

  /** Construct the sequence. */
  public A111054() {
    super(1, new SimpleTransformSequence(1, new A002193(), Z::square));
  }
}
