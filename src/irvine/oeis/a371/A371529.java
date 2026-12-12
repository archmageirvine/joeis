package irvine.oeis.a371;

import irvine.oeis.a000.A000204;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A371529 Decimal expansion of Product_{k&gt;=2} (1 + (-1)^k/Lucas(k)).
 * @author Gregory Morse
 */
public class A371529 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A371529() {
    super(1, reciprocalSequence(() -> new A000204().skip(1), k -> (k & 1) != 0, 2));
  }
}
