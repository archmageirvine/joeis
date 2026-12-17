package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009321 E.g.f. log(1 + log(1+x)*exp(x)).
 * @author Georg Fischer
 */
public class A009321 extends EgfSequence {

  /** Construct the sequence. */
  public A009321() {
    super(0, "log(1+(log(1+x)*exp(x)))");
  }
}
