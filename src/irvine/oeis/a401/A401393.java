package irvine.oeis.a401;

import irvine.math.q.Q;
import irvine.oeis.a305.A305007;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A401393 a(n) = n / A305007(n), where A305007 are the denominators of coefficients in expansion of Sum_{k&gt;=1} x^k/(k*(1 + x^k)).
 * @author Gregory Morse
 */
public class A401393 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A401393() {
    super(1, new A305007(), (n, v) -> {
      final Q value = new Q(n, v);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
