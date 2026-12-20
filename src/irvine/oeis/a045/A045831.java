package irvine.oeis.a045;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A045831 Number of 4-core partitions of n.
 * @author Sean A. Irvine
 */
public class A045831 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A045831() {
    super(0, "A010815(x^4)^4/A010815(x)");
  }
}
