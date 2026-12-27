package irvine.oeis.a289;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A289190 Numbers k such that k^2 with last digit deleted is a prime.
 * @author Gregory Morse
 */
public class A289190 extends FilterSequence {

  /** Construct the sequence. */
  public A289190() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> new Q(n.square(), 10).floor().isProbablePrime());
  }
}
