package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;

/**
 * A258877 Primes p=prime(m) such that both p and m have the same digital root.
 * @author Gregory Morse
 */
public class A258877 extends LambdaSequence {

  /** Construct the sequence. */
  public A258877() {
    this(DirectSequence.create(new A000040()), DirectSequence.forceCreate(1, new A258876()));
  }

  private A258877(final DirectSequence a000040, final DirectSequence a258876) {
    super(1, n -> a000040.a(a258876.a(Z.valueOf(n))));
  }
}
