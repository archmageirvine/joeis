package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a007.A007918;
import irvine.oeis.a174.A174973;

/**
 * A279105 a(n), n&gt;1, is the smallest number k whose symmetric representation of sigma(k) has two parts and has a larger number of legs in its two parts than a(n-1); a(1)=3.
 * @author Gregory Morse
 */
public class A279105 extends LambdaSequence {

  /** Construct the sequence. */
  public A279105() {
    this(DirectSequence.forceCreate(0, new A007918()), DirectSequence.forceCreate(1, new A174973()));
  }

  private A279105(final DirectSequence a007918, final DirectSequence a174973) {
    super(1, n ->
      a174973.a(Z.valueOf(n)).multiply(a007918.a(a174973.a(Z.valueOf(n)).multiply(2).add(1))));
  }
}
