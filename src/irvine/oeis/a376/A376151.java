package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A376151 TARDIS numbers: the sum of the first and last digits of the decimal expansion is less than the sum of the middle digits.
 * @author Gregory Morse
 */
public class A376151 extends FilterSequence {

  /** Construct the sequence. */
  public A376151() {
    super(1, new A000027(), n -> Functions.LEADING_DIGIT.z(n).add(n.mod(10)).multiply2().compareTo(Functions.DIGIT_SUM.z(n)) < 0);
  }
}
