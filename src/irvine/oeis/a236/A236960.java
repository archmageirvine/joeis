package irvine.oeis.a236;

import irvine.oeis.LambdaSequence;

/**
 * A236960 Given g.f. A(x) of this sequence, triangle A236961 transforms the diagonals in the table of successive iterations of A(x) such that A236961(n,0) = n^n.
 * iterations of A(x) such that A236961(n,0) = n^n.
 * @author Gregory Morse
 */
public class A236960 extends LambdaSequence {

  /** Construct the sequence. */
  public A236960() {
    super(1, new A236961()::rootCoefficient);
  }
}
