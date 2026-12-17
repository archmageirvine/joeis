package irvine.oeis.a004;

import irvine.oeis.gf.EgfSequence;

/**
 * A004122 Generalized weak orders on n points.
 * @author Sean A. Irvine
 */
public class A004122 extends EgfSequence {

  /** Construct the sequence. */
  public A004122() {
    super(1, "1/(2-exp(x)*exp(exp(x)-1))");
  }
}
