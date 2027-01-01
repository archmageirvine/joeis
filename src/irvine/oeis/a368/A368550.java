package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A368550 Numbers such that the square root of the sum of each digit cubed is equal to the digital sum of the number.
 * @author Gregory Morse
 */
public class A368550 extends FilterSequence {

  /** Construct the sequence. */
  public A368550() {
    super(1, new A001477(), k -> Functions.DIGIT_SUM_CUBES.z(k).equals(Functions.DIGIT_SUM.z(k).square()));
  }
}
