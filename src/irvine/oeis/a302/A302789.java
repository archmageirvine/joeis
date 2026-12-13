package irvine.oeis.a302;

import irvine.oeis.a223.A223491;

/**
 * A302789 Number of times the largest Fermi-Dirac factor of n is the largest Fermi-Dirac factor for numbers &lt;= n; a(1) = 1.
 * @author Gregory Morse
 */
public class A302789 extends A302788 {

  /** Construct the sequence. */
  public A302789() {
    super(new A223491());
  }
}
