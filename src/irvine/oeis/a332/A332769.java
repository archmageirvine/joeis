package irvine.oeis.a332;

import irvine.oeis.a054.A054429;
import irvine.oeis.a258.A258996;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A332769 Permutation of the positive integers: a(n) = A258996(A054429(n)) = A054429(A258996(n)).
 * @author Gregory Morse
 */
public class A332769 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A332769() {
    super(1, new A258996(), new A054429()::a);
  }
}
