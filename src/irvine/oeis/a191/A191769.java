package irvine.oeis.a191;

import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A191769 G.f. A(x) satisfies: A(x) = 1 + Sum_{n&gt;=1} x^n*A(x)^A006519(n) where A006519(n) = highest power of 2 dividing n.
 * @author Gregory Morse
 */
public class A191769 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A191769() {
    super((k, s) -> RING.pow(s, Long.lowestOneBit(k)));
  }
}
