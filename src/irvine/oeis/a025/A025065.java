package irvine.oeis.a025;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A025065 Number of palindromic partitions of n.
 * @author Sean A. Irvine
 */
public class A025065 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A025065() {
    super(0, "1/((1-x)*A010815(x^2))");
  }
}
