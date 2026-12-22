package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001414;

/**
 * A107463 a(0)=0, a(n)=1 if n is 1 or is a prime, otherwise sum of prime factors of n with multiplicity.
 * @author Gregory Morse
 */
public class A107463 extends LambdaSequence {

  /** Construct the sequence. */
  public A107463() {
    this(DirectSequence.create(new A001414()));
  }

  private A107463(final DirectSequence a001414) {
    super(0, n ->
      (Z.valueOf(n)
        .compareTo(Z.ONE) <= 0) ? Z.valueOf(n) : (Z.valueOf(n).isProbablePrime() ? Z.ONE : a001414.a(Z.valueOf(n))));
  }
}
