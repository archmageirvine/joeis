package irvine.oeis.a271;

import irvine.oeis.SumRepresentationSequence;

/**
 * A271365 Number of ordered ways to write n as u^2 + v^3 + x^4 + y^5 + z^6, where u is a positive integer, and v, x, y, z are nonnegative integers.
 * @author Gregory Morse
 */
public class A271365 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A271365() {
    super(1, k -> k.add(1).square(), k -> k.pow(3), k -> k.pow(4), k -> k.pow(5), k -> k.pow(6));
  }
}
