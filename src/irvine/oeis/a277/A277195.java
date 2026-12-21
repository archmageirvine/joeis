package irvine.oeis.a277;

import irvine.oeis.a022.A022290;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A277195 Permutation of nonnegative integers: a(n) = A022290(A277010(n)).
 * @author Gregory Morse
 */
public class A277195 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A277195() {
    super(1, new A022290(), new A277010());
  }
}
