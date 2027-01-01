package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A124695 Numbers n such that sum of digits of n^2 = sum of digits of (reverse n)^2.
 * @author Gregory Morse
 */
public class A124695 extends FilterSequence {

  /** Construct the sequence. */
  public A124695() {
    super(1, new A001477(), k -> Functions.DIGIT_SUM.z(k.square()).equals(Functions.DIGIT_SUM.z(Functions.REVERSE.z(k).square())));
  }
}
