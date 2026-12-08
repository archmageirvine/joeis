package irvine.oeis.a242;

import irvine.oeis.LambdaSequence;

/**
 * A242843 Number of compositions of n with difference 3 between the number of odd parts and the number of even parts, both counted without multiplicity.
 * parts, both counted without multiplicity.
 * @author Gregory Morse
 */
public class A242843 extends LambdaSequence {

  /** Construct the sequence. */
  public A242843() {
    super(9, new A242626().column(3));
  }
}
