package irvine.oeis.a337;

import irvine.oeis.a000.A000045;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A337668 Decimal expansion of Product_{n&gt;=1} (1+1/Fibonacci(n)).
 * @author Gregory Morse
 */
public class A337668 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A337668() {
    super(2, reciprocalSequence(() -> new A000045().skip(1), k -> false, 2));
  }
}
