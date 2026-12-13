package irvine.oeis.a132;

import irvine.oeis.cons.RapidProductExpansion;

/**
 * A132325 Decimal expansion of Product_{k&gt;=0} (1+1/10^k).
 * @author Gregory Morse
 */
public class A132325 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A132325() {
    super(1, geometric(10, 1, 1, 0));
  }
}
