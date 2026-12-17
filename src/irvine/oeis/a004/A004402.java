package irvine.oeis.a004;

import irvine.oeis.transform.EtaProductSequence;

/**
 * A004402 Expansion of 1 / Sum_{n=-oo..oo} x^(n^2).
 * @author Sean A. Irvine
 */
public class A004402 extends EtaProductSequence {

  /** Construct the sequence. */
  public A004402() {
    super(0, "[1,2;2,-5;4,2]");
  }
}
