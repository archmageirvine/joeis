package irvine.oeis.a332;

import irvine.oeis.DirectSequence;
import irvine.oeis.a243.A243071;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A332811 a(n) = A243071(A332808(n)).
 * @author Gregory Morse
 */
public class A332811 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A332811() {
    super(1, DirectSequence.create(new A243071()), new A332808());
  }
}
