package irvine.oeis.a242;

import irvine.oeis.LambdaSequence;

/**
 * A242842 Number of compositions of n with difference 2 between the number of odd parts and the number of even parts, both counted without multiplicity.
 * parts, both counted without multiplicity.
 * @author Gregory Morse
 */
public class A242842 extends LambdaSequence {

  /** Construct the sequence. */
  public A242842() {
    super(4, new A242626().column(2));
  }
}
