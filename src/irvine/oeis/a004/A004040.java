package irvine.oeis.a004;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A004040 Inversion of A000257.
 * @author Sean A. Irvine
 */
public class A004040 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A004040() {
    super(0, "A000257(x)/(1-x*A000257(x))");
  }
}
