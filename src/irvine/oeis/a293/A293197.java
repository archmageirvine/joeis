package irvine.oeis.a293;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A293197 E.g.f.: Product_{m&gt;0} (1+x^m+x^(2*m)/2!+x^(3*m)/3!+x^(4*m)/4!+x^(5*m)/5!).
 * @author Gregory Morse
 */
public class A293197 extends EgfProductSequence {

  /** Construct the sequence. */
  public A293197() {
    super(1, "1+x+x^2/2+x^3/6+x^4/24+x^5/120");
  }
}
