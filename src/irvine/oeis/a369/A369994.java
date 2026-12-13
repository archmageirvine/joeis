package irvine.oeis.a369;

import irvine.oeis.a006.A006882;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A369994 Decimal expansion of Product_{k&gt;=2} (1 - 1/k!!).
 * @author Gregory Morse
 */
public class A369994 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A369994() {
    super(0, reciprocalSequence(() -> new A006882().skip(2), k -> true, 2));
  }
}
