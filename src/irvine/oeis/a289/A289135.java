package irvine.oeis.a289;

import irvine.math.q.Q;
import irvine.oeis.a109.A109953;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A289135 Prime numbers p such that 3*p - 2 is the square of a prime number.
 * @author Gregory Morse
 */
public class A289135 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A289135() {
    super(1, new A109953(), v -> {
      final Q value = new Q(v.square().add(2), 3);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
