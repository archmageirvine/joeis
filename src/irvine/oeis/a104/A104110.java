package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A104110 Nonnegative numbers k such that k^2 + 42 is prime.
 * @author Gregory Morse
 */
public class A104110 extends FilterSequence {

  /** Construct the sequence. */
  public A104110() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n -> n.square().add(42).isProbablePrime());
  }
}
