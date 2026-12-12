package irvine.oeis.a371;

import irvine.oeis.a000.A000204;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A371530 Decimal expansion of Product_{k&gt;=1} (1 - (-1)^k/Lucas(k)).
 * @author Gregory Morse
 */
public class A371530 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A371530() {
    super(1, reciprocalSequence(A000204::new, k -> (k & 1) != 0, 2));
  }
}
