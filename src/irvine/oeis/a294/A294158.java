package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a291.A291844;

/**
 * A294158 Row sums of A291844.
 * @author Gregory Morse
 */
public class A294158 extends LambdaSequence {

  /** Construct the sequence. */
  public A294158() {
    super(0, A291844.specialize(Z.ONE));
  }
}
