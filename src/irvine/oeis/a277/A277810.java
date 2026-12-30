package irvine.oeis.a277;

import irvine.oeis.a019.A019565;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A277810 Square array A(r,c) = A019565(A277820(r,c)), read by descending antidiagonals as A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), etc.
 * @author Gregory Morse
 */
public class A277810 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A277810() {
    super(1, new A277820(), new A019565()::a);
  }
}
