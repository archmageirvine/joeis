package irvine.oeis.a328;

import irvine.oeis.a110.A110240;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328104 a(n) = A163617(A110240(n)) = A110240(n) OR 2*A110240(n).
 * @author Gregory Morse
 */
public class A328104 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A328104() {
    super(0, new A110240(), v -> v.or(v.multiply2()));
  }
}
