package irvine.oeis.a242;

import irvine.oeis.LambdaSequence;

/**
 * A242845 Number of compositions of n with difference 5 between the number of odd parts and the number of even parts, both counted without multiplicity.
 * parts, both counted without multiplicity.
 * @author Gregory Morse
 */
public class A242845 extends LambdaSequence {

  /** Construct the sequence. */
  public A242845() {
    super(25, new A242626().column(5));
  }
}
