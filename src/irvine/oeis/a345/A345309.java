package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A345309 Numbers whose digital sum coincides with digital sum of their largest proper divisor.
 * @author Gregory Morse
 */
public class A345309 extends FilterSequence {

  /** Construct the sequence. */
  public A345309() {
    super(1, new A000027().skip(1), k -> Functions.DIGIT_SUM.z(k).equals(Functions.DIGIT_SUM.z(k.divide(Functions.LPF.z(k)))));
  }
}
