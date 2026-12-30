package irvine.oeis.a378;

import irvine.oeis.LambdaSequence;

/**
 * A378008 a(n) = b(5*n+1), with the sequence {b(n)} having Dirichlet g.f. Product_{chi} L(chi,s), where chi runs through all Dirichlet characters modulo 5; 5th column of A378007.
 * @author Gregory Morse
 */
public class A378008 extends LambdaSequence {

  protected A378008(final long k) {
    super(0, n -> A378006.coefficient(Math.addExact(Math.multiplyExact(k, n), 1), k));
  }

  /** Construct the sequence. */
  public A378008() {
    this(5);
  }
}
