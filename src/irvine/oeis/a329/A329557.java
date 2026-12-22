package irvine.oeis.a329;

import irvine.math.q.Q;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A329557 Smallest MM-number of a set of n nonempty sets.
 * @author Gregory Morse
 */
public class A329557 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A329557() {
    super(0, new A329558().skip(1), v -> {
      final Q value = new Q(v, 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
