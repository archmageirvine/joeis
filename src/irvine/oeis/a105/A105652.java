package irvine.oeis.a105;

import irvine.math.q.Q;
import irvine.oeis.a174.A174734;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A105652 Numbers k such that p1=2k+3, p2=4k+5 and p3=6k+7 are all prime.
 * @author Gregory Morse
 */
public class A105652 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A105652() {
    super(1, new A174734(), v -> {
      final Q value = new Q(v.subtract(3), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
