package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.FractranProgram;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a350.A350663;
import irvine.oeis.a350.A350664;

/**
 * A400295 Successor function of Conway's POLYGAME FRACTRAN program, with -1 for values where it isn't defined.
 * @author Gregory Morse
 */
public class A400295 extends LambdaSequence {

  private static final FractranProgram POLYGAME = new FractranProgram(new A350663(), new A350664(), 24);

  /** Construct the sequence. */
  public A400295() {
    super(0, n -> POLYGAME.step(Z.valueOf(n)));
  }
}
