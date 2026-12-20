package irvine.oeis.a022;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A022726 Expansion of 1/Product_{m&gt;=1} (1 - m*q^m)^2.
 * @author Sean A. Irvine
 */
public class A022726 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A022726() {
    super(0, "1/A022662(x)");
  }
}
