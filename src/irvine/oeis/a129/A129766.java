package irvine.oeis.a129;

import irvine.oeis.a005.A005556;

/**
 * A129766 Triangular array read by rows, made up of traditional exceptional groups plus A1: as A1,G2,F4,E6,E7,E8 as m(i) exponents as in A005556, A005763, A005776.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A129766 extends A005556 {

  /** Construct the sequence. */
  public A129766() {
    super(Statistic.EXPONENTS);
  }
}
