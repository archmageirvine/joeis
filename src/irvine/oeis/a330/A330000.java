package irvine.oeis.a330;

import irvine.math.cr.CR;
import irvine.oeis.a329.A329998;
import irvine.oeis.cons.BeattySequence;

/**
 * A330000 Beatty sequence for sqrt(x+1), where 1/sqrt(x-1) + 1/sqrt(x+1) = 1.
 * @author Gregory Morse
 */
public class A330000 extends BeattySequence {

  /** Construct the sequence. */
  public A330000() {
    super(1, new A329998().getCR().add(CR.ONE).sqrt());
  }
}
