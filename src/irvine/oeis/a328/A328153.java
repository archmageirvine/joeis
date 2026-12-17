package irvine.oeis.a328;

import irvine.oeis.gf.EgfSequence;

/**
 * A328153 Number of set partitions of [n] such that at least one of the block sizes is 3.
 * @author Georg Fischer
 */
public class A328153 extends EgfSequence {

  /** Construct the sequence. */
  public A328153() {
    super(0, "exp(exp(x)-1)-exp(exp(x)-1-x^3/6)");
  }
}
