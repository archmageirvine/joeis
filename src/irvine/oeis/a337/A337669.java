package irvine.oeis.a337;

import irvine.oeis.a000.A000045;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A337669 Decimal expansion of Product_{n&gt;=3} (1-1/Fibonacci(n)).
 * @author Gregory Morse
 */
public class A337669 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A337669() {
    super(0, reciprocalSequence(() -> new A000045().skip(3), k -> true, 2));
  }
}
