package irvine.oeis.a330;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A330863 Decimal expansion of Product_{k&gt;=1} (1 + 1/(-2)^k).
 * @author Gregory Morse
 */
public class A330863 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A330863() {
    super(0, geometric(-2, 1, 1, 1));
  }
}
