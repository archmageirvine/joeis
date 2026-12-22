package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A104636 Even n such that 2n+1 is prime.
 * @author Gregory Morse
 */
public class A104636 extends FilterSequence {

  /** Construct the sequence. */
  public A104636() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(2)), n -> n.multiply(2).add(1).isProbablePrime());
  }
}
