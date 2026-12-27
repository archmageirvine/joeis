package irvine.oeis.a329;

import irvine.math.cr.CR;
import irvine.oeis.cons.BeattySequence;

/**
 * A329999 Beatty sequence for sqrt(x-1), where 1/sqrt(x-1) + 1/sqrt(x+1) = 1.
 * @author Gregory Morse
 */
public class A329999 extends BeattySequence {

  /** Construct the sequence. */
  public A329999() {
    super(1, new A329998().getCR().subtract(CR.ONE).sqrt());
  }
}
