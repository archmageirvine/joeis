package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a045.A045943;
import irvine.oeis.a141.A141468;

/**
 * A179896 Sum of the numbers between k := n-th nonprime and 2k (like a jump in a Sieve of Eratosthenes).
 * @author Gregory Morse
 */
public class A179896 extends LambdaSequence {

  /** Construct the sequence. */
  public A179896() {
    this(DirectSequence.forceCreate(0, new A045943()), DirectSequence.forceCreate(1, new A141468()));
  }

  private A179896(final DirectSequence a045943, final DirectSequence a141468) {
    super(1, n -> a045943.a(a141468.a(Z.valueOf(n).add(1)).subtract(1)));
  }
}
