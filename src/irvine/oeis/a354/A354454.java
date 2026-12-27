package irvine.oeis.a354;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;

/**
 * A354454 Nearest integer to sqrt(8*Pi*n).
 * @author Gregory Morse
 */
public class A354454 extends LambdaSequence {

  /** Construct the sequence. */
  public A354454() {
    super(0, n -> CR.PI.multiply(8).multiply(n).sqrt().round());
  }
}
