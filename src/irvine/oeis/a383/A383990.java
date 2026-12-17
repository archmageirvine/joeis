package irvine.oeis.a383;

import irvine.oeis.gf.EgfSequence;

/**
 * A383990 Series expansion of the exponential generating function exp(-dend(-x))-1 where dend(x) = (1 - sqrt(1+4*x)) / (2*x) + 1 (given by A000108).
 * @author Sean A. Irvine
 */
public class A383990 extends EgfSequence {

  /** Construct the sequence. */
  public A383990() {
    super(0, "exp(1+(1-sqrt(1+4*x))/(2*x))-1");
  }
}
