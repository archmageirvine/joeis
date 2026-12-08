package irvine.oeis.a242;

import irvine.oeis.LambdaSequence;

/**
 * A242839 Number of compositions of n with difference -2 between the number of odd parts and the number of even parts, both counted without multiplicity.
 * parts, both counted without multiplicity.
 * @author Gregory Morse
 */
public class A242839 extends LambdaSequence {

  /** Construct the sequence. */
  public A242839() {
    super(6, new A242626().column(-2));
  }
}
