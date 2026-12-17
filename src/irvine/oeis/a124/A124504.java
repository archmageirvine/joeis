package irvine.oeis.a124;

import irvine.oeis.gf.EgfSequence;

/**
 * A124504 Number of partitions of an n-set without blocks of size 3.
 * @author Georg Fischer
 */
public class A124504 extends EgfSequence {

  /** Construct the sequence. */
  public A124504() {
    super(0, "exp(exp(x)-1-x^3/6)");
  }
}
