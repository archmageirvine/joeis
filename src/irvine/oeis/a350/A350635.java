package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.MultisetComponents;

/**
 * A350635 Triangle read by rows: T(n,k) is the number of n-element unlabeled P-series with k connected components.
 * @author Gregory Morse
 */
public class A350635 extends MultisetComponents {

  /** Construct the sequence. */
  public A350635() {
    super(1, new LambdaSequence(1, n -> n == 1 ? Z.ONE : Z.ONE.shiftLeft(n - 1).subtract(1)));
  }
}
