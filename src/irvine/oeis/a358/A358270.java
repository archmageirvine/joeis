package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A358270 Numbers whose sum of digits is even and that have an even number of even digits.
 * @author Gregory Morse
 */
public class A358270 extends FilterSequence {

  /** Construct the sequence. */
  public A358270() {
    super(1, new A000027(), k -> Functions.DIGIT_SUM.z(k).isEven() && Functions.DIGIT_LENGTH.z(k).isEven());
  }
}
