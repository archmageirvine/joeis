package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.FractranProgram;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a365.A365328;
import irvine.oeis.a365.A365329;

/**
 * A400288 Successor function of the FRACTRAN program COLLATZGAME (A365328/A365329).
 * @author Gregory Morse
 */
public class A400288 extends LambdaSequence {

  private static final FractranProgram COLLATZGAME = new FractranProgram(new A365328(), new A365329(), 10);

  /** Construct the sequence. */
  public A400288() {
    super(0, n -> COLLATZGAME.step(Z.valueOf(n)));
  }
}
