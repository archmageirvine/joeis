package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a089.A089233;

/**
 * A321519 Let d(n,i), i = 1..k be the k divisors of n^2 + 1 (the number 1 is not counted). a(n) is the number of ordered pairs d(n,i) &lt; d(n,j) such that gcd(d(n,i), d(n,j)) = 1.
 * @author Gregory Morse
 */
public class A321519 extends LambdaSequence {

  /** Construct the sequence. */
  public A321519() {
    this(DirectSequence.forceCreate(1, new A089233()));
  }

  private A321519(final DirectSequence a089233) {
    super(1, n -> a089233.a(Z.valueOf(n).square().add(1)));
  }
}
