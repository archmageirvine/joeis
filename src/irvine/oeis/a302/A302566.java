package irvine.oeis.a302;

import irvine.oeis.a300.A300907;

/**
 * A302566 a(n) is the least positive integer not yet in the sequence in which the largest digit of a(n-2) appears among its digits, and a(n) cannot share digits with a(n-1); a(1) = 1, a(2) = 2.
 * @author Gregory Morse
 */
public class A302566 extends A300907 {

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (value(k) & value(last)) == 0 && super.accept(n, older, last, k);
  }
}
