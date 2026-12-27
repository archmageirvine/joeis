package irvine.oeis.a329;

import irvine.oeis.a236.A236229;
import irvine.oeis.cons.BeattySequence;

/**
 * A329978 Beatty sequence for log x, where 1/x + 1/(log x) = 1.
 * @author Gregory Morse
 */
public class A329978 extends BeattySequence {

  /** Construct the sequence. */
  public A329978() {
    super(1, new A236229().getCR().log());
  }
}
