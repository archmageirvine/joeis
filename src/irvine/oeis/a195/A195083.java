package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.LambdaSequence;

/**
 * A195083 Interspersion fractally induced by (1+[2*n/3]), where [ ] = floor; a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A195083 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195083() {
    super(new LambdaSequence(1, k -> Z.valueOf(1 + 2 * k / 3)), Mode.ARRAY);
  }
}
