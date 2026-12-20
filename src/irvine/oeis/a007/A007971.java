package irvine.oeis.a007;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A007971 INVERTi transform of central trinomial coefficients (A002426).
 * @author Sean A. Irvine
 */
public class A007971 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A007971() {
    super(0, "1-sqrt(1-2*x-3*x^2)");
  }
}
