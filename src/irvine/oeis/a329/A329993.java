package irvine.oeis.a329;

import irvine.oeis.cons.BeattySequence;

/**
 * A329993 Beatty sequence for x^2, where 1/x^2 + 1/2^x = 1.
 * @author Gregory Morse
 */
public class A329993 extends BeattySequence {

  /** Construct the sequence. */
  public A329993() {
    super(1, new A329992().getCR().square());
  }
}
