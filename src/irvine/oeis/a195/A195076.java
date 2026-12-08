package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.LambdaSequence;

/**
 * A195076 Fractalization of (1+[n/3]), where [ ]=floor.
 * @author Gregory Morse
 */
public class A195076 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195076() {
    super(new LambdaSequence(1, k -> Z.valueOf(1 + k / 3)), Mode.FRACTAL);
  }
}
