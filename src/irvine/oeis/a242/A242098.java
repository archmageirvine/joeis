package irvine.oeis.a242;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A242098 Numbers n such that the residue of n modulo floor(sqrt(n)) is prime.
 * @author Gregory Morse
 */
public class A242098 extends FilterSequence {

  /** Construct the sequence. */
  public A242098() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.mod(n.sqrt()).abs().isProbablePrime());
  }
}
