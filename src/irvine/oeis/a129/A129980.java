package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a006.A006882;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A129980 Sum of the digits of the sum of n!!, with n&gt;=0.
 * @author Gregory Morse
 */
public class A129980 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A129980() {
    super(0, new PartialSumSequence(new A006882()), v -> Functions.DIGIT_SUM.z(v));
  }
}
