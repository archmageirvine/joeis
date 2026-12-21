package irvine.oeis.a176;

import irvine.oeis.Combiner;
import irvine.oeis.a008.A008292;

/**
 * A176488 Triangle T(n,k) = A008292(n+1,k+1) + A176487(n,k) - 1, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A176488 extends Combiner {

  /** Construct the sequence. */
  public A176488() {
    super(0, new A008292(), new A176487(), (x, y) -> x.add(y).subtract(1));
  }
}
