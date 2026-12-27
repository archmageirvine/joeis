package irvine.oeis.a330;

import irvine.math.cr.CR;
import irvine.oeis.a255.A255249;
import irvine.oeis.cons.BeattySequence;

/**
 * A330003 Beatty sequence for (x+1)^2, where 1/x + 1/(x+1)^2 = 1.
 * @author Gregory Morse
 */
public class A330003 extends BeattySequence {

  /** Construct the sequence. */
  public A330003() {
    super(1, new A255249().getCR().add(CR.ONE).square());
  }
}
