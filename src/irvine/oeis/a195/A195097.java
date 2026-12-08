package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.LambdaSequence;

/**
 * A195097 Fractalization of (1+[3n/4]), where [ ] = floor.
 * @author Gregory Morse
 */
public class A195097 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195097() {
    super(new LambdaSequence(1, k -> Z.valueOf(1 + 3 * k / 4)), Mode.FRACTAL);
  }
}
