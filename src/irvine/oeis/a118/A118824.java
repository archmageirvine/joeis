package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.InterleaveSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a006.A006519;

/**
 * A118824 2-adic continued fraction of zero, where a(n) = -2 if n is odd, A006519(n/2) otherwise.
 * @author Gregory Morse
 */
public class A118824 extends InterleaveSequence {

  /** Construct the sequence. */
  public A118824() {
    super(1, new LambdaSequence(1, n -> Z.valueOf(-2)), new A006519());
  }
}
