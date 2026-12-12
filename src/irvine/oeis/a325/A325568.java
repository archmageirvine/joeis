package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325568
 * @author Gregory Morse
 */
public class A325568 extends LambdaSequence {

  static int depth(Z n) {
    int depth = 0;
    while (!n.isOne()) {
      n = A325567.largestProper(n);
      ++depth;
    }
    return depth;
  }

  /** Construct the sequence. */
  public A325568() {
    super(1, n -> Z.valueOf(depth(Z.valueOf(n))));
  }
}
