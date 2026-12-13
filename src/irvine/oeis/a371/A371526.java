package irvine.oeis.a371;

import irvine.oeis.a000.A000204;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A371526 Decimal expansion of Product_{k&gt;=2} (1 - 1/Lucas(k)).
 * @author Gregory Morse
 */
public class A371526 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A371526() {
    super(0, reciprocalSequence(() -> new A000204().skip(1), k -> true, 2));
  }
}
