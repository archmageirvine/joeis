package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.LambdaSequence;

/**
 * A195082 Fractalization of (1+[2*n/3]), where [ ] = floor.
 * @author Gregory Morse
 */
public class A195082 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195082() {
    super(new LambdaSequence(1, k -> Z.valueOf(1 + 2 * k / 3)), Mode.FRACTAL);
  }
}
