package irvine.oeis.a293;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A293138 E.g.f.: Product_{m&gt;0} (1+x^m+x^(2*m)/2!).
 * @author Gregory Morse
 */
public class A293138 extends EgfProductSequence {

  /** Construct the sequence. */
  public A293138() {
    super(1, "1+x+x^2/2");
  }
}
