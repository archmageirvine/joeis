package irvine.oeis.a057;

import irvine.oeis.gf.EgfSequence;

/**
 * A057837 Number of partitions of a set of n elements where the partitions are of size &gt; 3.
 * @author Georg Fischer
 */
public class A057837 extends EgfSequence {

  /** Construct the sequence. */
  public A057837() {
    super(0, "exp(exp(x)-1-x-x^2/2-x^3/6)");
  }
}
