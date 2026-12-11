package irvine.oeis.a246;

import irvine.oeis.base.DyckPathPatternTriangle;

/**
 * A246188 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k occurrences of the string ududu, where u=(1,1), d=(1,-1).
 * @author Gregory Morse
 */
public class A246188 extends DyckPathPatternTriangle {

  /** Construct the sequence. */
  public A246188() {
    super("UDUDU", 2, 1);
  }
}
