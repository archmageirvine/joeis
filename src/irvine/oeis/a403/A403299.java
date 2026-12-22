package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403299 Number of unordered pairs of distinct triples (a,b,c) in {0,...,n}^3 having equal sums a+b+c and equal differences c-a.
 * @author Gregory Morse
 */
public class A403299 extends GfSequence {

  /** Construct the sequence. */
  public A403299() {
    super(0, "-x^2*(x^4+6*x^3+13*x^2+10*x+4)/((x+1)^3*(x-1)^5)");
  }
}
