package irvine.oeis.a229;

import irvine.math.cr.CR;

/**
 * A229923 Decimal expansion of self-generating continued fraction with first term sqrt(2).
 * @author Gregory Morse
 */
public class A229923 extends A229779 {

  /** Construct the sequence. */
  public A229923() {
    super(CR.TWO.sqrt());
  }
}
