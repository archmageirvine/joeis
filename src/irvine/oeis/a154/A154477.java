package irvine.oeis.a154;

import irvine.oeis.a080.A080069;
import irvine.oeis.a153.A153240;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A154477 a(n) = A153240(A080068(n)).
 * @author Gregory Morse
 */
public class A154477 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A154477() {
    super(new A080069(), k -> A153240.balance(k, true));
  }
}
