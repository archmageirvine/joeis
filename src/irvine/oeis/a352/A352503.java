package irvine.oeis.a352;

import irvine.oeis.SumRepresentationSequence;

/**
 * A352503 Number of ways to write n as w^3 + 2*x^3 + 4*y^3 + 5*z^3 + t^6, where w is a positive integer, and x,y,z,t are nonnegative integers.
 * @author Gregory Morse
 */
public class A352503 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A352503() {
    super(1, k -> k.add(1).pow(3), k -> k.pow(3).multiply(2), k -> k.pow(3).multiply(4), k -> k.pow(3).multiply(5), k -> k.pow(6));
  }
}
