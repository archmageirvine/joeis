package irvine.oeis.a293;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A293195 E.g.f.: Product_{m&gt;0} (1+x^m+x^(2*m)/2!+x^(3*m)/3!).
 * @author Gregory Morse
 */
public class A293195 extends EgfProductSequence {

  /** Construct the sequence. */
  public A293195() {
    super(1, "1+x+x^2/2+x^3/6");
  }
}
