package irvine.oeis.a057;

import irvine.oeis.gf.EgfSequence;

/**
 * A057814 Number of partitions of an n-set into blocks of size &gt; 4.
 * @author Georg Fischer
 */
public class A057814 extends EgfSequence {

  /** Construct the sequence. */
  public A057814() {
    super(0, "exp(exp(x)-1-x-x^2/2-x^3/6-x^4/24)");
  }
}
