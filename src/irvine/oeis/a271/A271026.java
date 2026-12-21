package irvine.oeis.a271;

import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a001.A001318;

/**
 * A271026 Number of ordered ways to write n as x^7 + y^4 + z^3 + w*(3w+1)/2, where x, y, z are nonnegative integers, and w is an integer.
 * @author Gregory Morse
 */
public class A271026 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A271026() {
    super(0, k -> k.pow(7), k -> k.pow(4), k -> k.pow(3), new A001318()::a);
  }
}
