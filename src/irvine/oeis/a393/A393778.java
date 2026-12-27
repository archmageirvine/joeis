package irvine.oeis.a393;

import irvine.oeis.cons.RapidZetaSum;

/**
 * A393778 Decimal expansion 1/zeta(2)^2 + Sum_{k&gt;=2} (1/zeta(k) - 1/zeta(k+1))^2.
 * @author Gregory Morse
 */
public class A393778 extends RapidZetaSum {

  /** Construct the sequence. */
  public A393778() {
    super(0, zeta(2).inverse().square(), 2, k -> zeta(k).inverse().subtract(zeta(k + 1).inverse()).square());
  }
}
