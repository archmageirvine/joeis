package irvine.oeis.a168;

import irvine.math.q.Q;
import irvine.oeis.a167.A167692;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A168044 Half of the even nonisolated nonprimes A167692.
 * @author Gregory Morse
 */
public class A168044 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A168044() {
    super(1, new A167692(), v -> {
      final Q value = new Q(v, 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
