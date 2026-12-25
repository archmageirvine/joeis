package irvine.oeis.a195;

import irvine.math.z.Z;
import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.LambdaSequence;

/**
 * A195077 Interspersion fractally induced by the insertion ranks p(n) = 1 + floor(n/3), n &gt;= 1, read by antidiagonals.
 * @author Gregory Morse
 */
public class A195077 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195077() {
    super(new LambdaSequence(1, n -> Z.valueOf(1 + n / 3)), Mode.ARRAY);
  }
}
