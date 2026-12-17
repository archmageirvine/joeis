package irvine.oeis.a128;

import irvine.oeis.gf.EgfSequence;

/**
 * A128103 Number of permutations of [n] with an even number of rises.
 *
 * E.g.f.: 1 + 1/2 (x/(1-x) + tanh(x) )
 * @author Georg Fischer
 */
public class A128103 extends EgfSequence {

  /** Construct the sequence. */
  public A128103() {
    super(0, "1+((1/2)*((x/(1-x))+tanh(x)))");
  }
}
