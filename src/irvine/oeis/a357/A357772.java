package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A357772 Numbers with a sum of digits which is not 7-smooth.
 * @author Gregory Morse
 */
public class A357772 extends FilterSequence {

  /** Construct the sequence. */
  public A357772() {
    super(1, new A000027(), n -> Functions.GPF.l(Functions.DIGIT_SUM.z(n)) > 7);
  }
}
