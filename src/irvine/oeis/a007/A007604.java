package irvine.oeis.a007;

import irvine.oeis.a060.A060730;

/**
 * A007604 a(n) = a(n-1) + a(n-1-(number of odd terms so far)).
 * @author Sean A. Irvine
 */
public class A007604 extends A060730 {

  /** Construct the sequence. */
  public A007604() {
    super(2);
  }

  @Override
  protected int residue(final int n) {
    return 1;
  }
}
