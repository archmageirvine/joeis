package irvine.oeis.a271;

import irvine.math.function.Functions;
import irvine.oeis.SumRepresentationSequence;

/**
 * A271106 Number of ordered ways to write n as x^6 + 3*y^3 + z^3 + w*(w+1)/2, where x and y are nonnegative integers, and z and w are positive integers.
 * @author Gregory Morse
 */
public class A271106 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A271106() {
    super(0, k -> k.pow(6), k -> k.pow(3).multiply(3), k -> k.add(1).pow(3), k -> Functions.TRIANGULAR.z(k.add(1)));
  }
}
