package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009785 Expansion of tanh(log(1+x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009785 extends EgfSequence {

  /** Construct the sequence. */
  public A009785() {
    super(0, "tanh((log(1+x)*exp(x)))");
  }
}
