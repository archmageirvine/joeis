package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a348.A348610;
import irvine.oeis.recur.OrderedFactorizationCount;

/**
 * A350139 Number of non-weakly alternating ordered factorizations of n.
 * @author Gregory Morse
 */
public class A350139 extends LambdaSequence {

  /** Construct the sequence. */
  public A350139() {
    super(1, n -> OrderedFactorizationCount.count(Z.valueOf(n)).subtract(A348610.alternating(n, true, false)));
  }
}
