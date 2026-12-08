package irvine.oeis.a242;

import irvine.oeis.LambdaSequence;

/**
 * A242841 Number of compositions of n with difference 1 between the number of odd parts and the number of even parts, both counted without multiplicity.
 * parts, both counted without multiplicity.
 * @author Gregory Morse
 */
public class A242841 extends LambdaSequence {

  /** Construct the sequence. */
  public A242841() {
    super(1, new A242626().column(1));
  }
}
