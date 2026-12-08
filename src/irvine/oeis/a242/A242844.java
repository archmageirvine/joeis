package irvine.oeis.a242;

import irvine.oeis.LambdaSequence;

/**
 * A242844 Number of compositions of n with difference 4 between the number of odd parts and the number of even parts, both counted without multiplicity.
 * parts, both counted without multiplicity.
 * @author Gregory Morse
 */
public class A242844 extends LambdaSequence {

  /** Construct the sequence. */
  public A242844() {
    super(16, new A242626().column(4));
  }
}
