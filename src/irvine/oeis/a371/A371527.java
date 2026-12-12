package irvine.oeis.a371;

import irvine.oeis.a000.A000045;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A371527 Decimal expansion of Product_{k&gt;=2} (1 + (-1)^k/Fibonacci(k)).
 * @author Gregory Morse
 */
public class A371527 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A371527() {
    super(1, reciprocalSequence(() -> new A000045().skip(2), k -> (k & 1) != 0, 2));
  }
}
