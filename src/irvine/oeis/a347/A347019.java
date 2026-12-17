package irvine.oeis.a347;

import irvine.oeis.gf.EgfSequence;

/**
 * A347019 E.g.f.: 1 / (1 + 6 * log(1 - x))^(1/6).
 * @author Georg Fischer
 */
public class A347019 extends EgfSequence {

  /** Construct the sequence. */
  public A347019() {
    super(0, "exp(-log(1+6*log(1-x))/6)");
  }
}
