package irvine.oeis.a371;

import irvine.oeis.a000.A000204;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A371525 Decimal expansion of Product_{k&gt;=1} (1 + 1/Lucas(k)).
 * @author Gregory Morse
 */
public class A371525 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A371525() {
    super(1, reciprocalSequence(A000204::new, k -> false, 2));
  }
}
