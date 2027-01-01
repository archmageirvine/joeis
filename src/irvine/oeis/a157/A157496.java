package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A157496 Composite numbers n where the largest digit m is equal to the sum of all digits of n except for one occurrence of m.
 * @author Gregory Morse
 */
public class A157496 extends FilterSequence {

  /** Construct the sequence. */
  public A157496() {
    super(1, new A002808(), n -> Functions.DIGIT_MAX.z(n).multiply2().equals(Functions.DIGIT_SUM.z(n)));
  }
}
