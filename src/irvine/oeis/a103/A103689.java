package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a034.A034693;
import irvine.oeis.a053.A053989;

/**
 * A103689 a(n) is the least k such that either k*n - 1 or k*n + 1 (or both) is prime.
 * @author Gregory Morse
 */
public class A103689 extends LambdaSequence {

  /** Construct the sequence. */
  public A103689() {
    this(DirectSequence.forceCreate(1, new A034693()), DirectSequence.forceCreate(1, new A053989()));
  }

  private A103689(final DirectSequence a034693, final DirectSequence a053989) {
    super(1, n -> a053989.a(Z.valueOf(n)).min(a034693.a(Z.valueOf(n))));
  }
}
