package irvine.oeis.a163;

import irvine.oeis.a054.A054238;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163904 Array A(i,j): Cycle size of each A054238(i,j) in permutation A163355, listed antidiagonally as A(0,0), A(0,1), A(1,0), A(0,2), A(1,1), A(2,0), ...
 * @author Gregory Morse
 */
public class A163904 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163904() {
    super(0, new A163890(), new A054238());
  }
}
