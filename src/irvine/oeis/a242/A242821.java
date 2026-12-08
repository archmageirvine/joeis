package irvine.oeis.a242;

import irvine.oeis.LambdaSequence;

/**
 * A242821 Number of compositions of n with equal number of even and odd parts, both counted without multiplicity.
 * @author Gregory Morse
 */
public class A242821 extends LambdaSequence {

  /** Construct the sequence. */
  public A242821() {
    super(0, new A242626().column(0));
  }
}
