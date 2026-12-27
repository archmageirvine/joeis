package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.DecimalDigitParity;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A111309 Absolute difference between the sum of the odd digits and the sum of the even digits of the n-th prime.
 * @author Gregory Morse
 */
public class A111309 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A111309() {
    super(1, new A000040(), p -> Z.valueOf(Math.abs(DecimalDigitParity.sumDifference(p))));
  }
}
