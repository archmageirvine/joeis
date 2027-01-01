package irvine.oeis.a261;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;

/**
 * A261791 The integer part of the surface area of the 4-dimensional sphere of radius n.
 * @author Gregory Morse
 */
public class A261791 extends LambdaSequence {

  /** Construct the sequence. */
  public A261791() {
    super(1, n -> CR.PI.square().multiply(2).multiply(CR.valueOf(n).pow(3)).floor());
  }
}
