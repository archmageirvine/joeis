package irvine.oeis.a283;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A283471 Numbers n &gt; 2 such that A004001(A004001(n-1)) = A004001(n-A004001(n-1)).
 * @author Gregory Morse
 */
public class A283471 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A283471() {
    super(1, 1, new A283470(), Z::isZero);
  }
}
