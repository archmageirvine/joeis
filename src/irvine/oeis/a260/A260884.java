package irvine.oeis.a260;

import irvine.oeis.gf.EgfSequence;

/**
 * A260884 Number of set partitions of a 2n-set into even blocks which have even length minus the number of partitions into even blocks which have odd length.
 *
 * E.g.f.: exp(1 - cosh(x)), even powers
 * @author Georg Fischer
 */
public class A260884 extends EgfSequence {

  /** Construct the sequence. */
  public A260884() {
    super(0, 2, "exp((1-cosh(x)))");
  }
}
