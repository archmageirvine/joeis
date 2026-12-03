package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a291.A291843;

/**
 * A294166 Row sums of A291843.
 * @author Gregory Morse
 */
public class A294166 extends LambdaSequence {

  /** Construct the sequence. */
  public A294166() {
    super(0, A291843.specialize(Z.ONE));
  }
}
