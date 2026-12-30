package irvine.oeis.a229;

import irvine.math.cr.CR;

/**
 * A229922 Decimal expansion of self-generating continued fraction with first term (1+sqrt(5))/2, the golden ratio.
 * @author Gregory Morse
 */
public class A229922 extends A229779 {

  /** Construct the sequence. */
  public A229922() {
    super(CR.PHI);
  }
}
