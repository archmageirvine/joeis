package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a014.A014612;

/**
 * A124270 a(n) = prime(A014612(n)) - A014612(prime(n)). Commutator [A000040,A014612] at n.
 * @author Gregory Morse
 */
public class A124270 extends LambdaSequence {

  /** Construct the sequence. */
  public A124270() {
    this(DirectSequence.create(new A000040()), DirectSequence.forceCreate(1, new A014612()));
  }

  private A124270(final DirectSequence a000040, final DirectSequence a014612) {
    super(1, n -> a000040.a(a014612.a(Z.valueOf(n))).subtract(a014612.a(a000040.a(Z.valueOf(n)))));
  }
}
