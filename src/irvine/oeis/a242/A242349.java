package irvine.oeis.a242;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242349 Largest power of 2 &lt;= n^2.
 * @author Gregory Morse
 */
public class A242349 extends LambdaSequence {

  /** Construct the sequence. */
  public A242349() {
    super(1, n -> Z.ONE.shiftLeft(Z.valueOf(n).square().bitLength() - 1));
  }
}
