package irvine.oeis.a262;

import irvine.oeis.SumRepresentationSequence;

/**
 * A262815 Number of ordered ways to write n as x^3 + y*(y+1)/2 + z*(3*z+1)/2, where x, y and z are nonnegative integers.
 * @author Gregory Morse
 */
public class A262815 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A262815() {
    super(0, k -> k.pow(3), k -> k.multiply(k.add(1)).divide(2), k -> k.multiply(k.multiply(3).add(1)).divide(2));
  }
}
