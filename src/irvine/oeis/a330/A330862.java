package irvine.oeis.a330;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A330862 Decimal expansion of Product_{k&gt;=1} (1 - 1/(-2)^k).
 * @author Gregory Morse
 */
public class A330862 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A330862() {
    super(1, geometric(-2, 1, -1, 1));
  }
}
