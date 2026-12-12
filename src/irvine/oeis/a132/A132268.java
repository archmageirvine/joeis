package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132268 Decimal expansion of Product_{k&gt;0} (1-1/12^k).
 * @author Gregory Morse
 */
public class A132268 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132268() {
    super(0, geometric(12, 1, -1, 1));
  }
}
