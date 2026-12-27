package irvine.oeis.a129;

import irvine.oeis.a005.A005556;

/**
 * A129844 Triangular sequence constructed from heights of irreducible representations of semi-simple Lie algebras (groups A1, G2, F4, E6, E7, E8).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A129844 extends A005556 {

  /** Construct the sequence. */
  public A129844() {
    super(Statistic.HEIGHTS);
  }
}
