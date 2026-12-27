package irvine.oeis.a329;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySequence;

/**
 * A329988 Beatty sequence for 2^x, where 1/x + 1/2^x = 1.
 * @author Gregory Morse
 */
public class A329988 extends BeattySequence {

  /** Construct the sequence. */
  public A329988() {
    super(1, CR.TWO.pow(new A329986().getCR()));
  }
}
