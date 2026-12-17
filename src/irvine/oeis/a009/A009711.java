package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009711 Expansion of e.g.f.: tan(tanh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009711 extends EgfSequence {

  /** Construct the sequence. */
  public A009711() {
    super(0, "tan(tanh(log(1+x)))");
  }
}
