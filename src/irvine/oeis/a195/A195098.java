package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.LambdaSequence;

/**
 * A195098 Interspersion fractally induced by (1+[3n/4]), where [ ] = floor; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A195098 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195098() {
    super(new LambdaSequence(1, k -> Z.valueOf(1 + 3 * k / 4)), Mode.ARRAY);
  }
}
