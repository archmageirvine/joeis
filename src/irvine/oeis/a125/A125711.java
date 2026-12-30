package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A125711 In the "3x+1" problem, let 1 denote a halving step and 0 denote an x-&gt;3x+1 step. Then a(n) is obtained by writing the sequence of steps needed to reach 1 from 2n and reading it as a decimal number.
 * @author Gregory Morse
 */
public class A125711 extends LambdaSequence {

  /** Construct the sequence. */
  public A125711() {
    super(1, n -> A125710.encode(Z.valueOf(n).multiply2(), false));
  }
}
