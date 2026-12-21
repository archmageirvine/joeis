package irvine.oeis.a164;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a076.A076290;
import irvine.oeis.a102.A102467;

/**
 * A164865 Sum of the distinct semiprime divisors of the n-th number with two or more distinct semiprime divisors.
 * @author Gregory Morse
 */
public class A164865 extends LambdaSequence {

  /** Construct the sequence. */
  public A164865() {
    this(DirectSequence.forceCreate(1, new A076290()), DirectSequence.forceCreate(1, new A102467()));
  }

  private A164865(final DirectSequence a076290, final DirectSequence a102467) {
    super(1, n -> a076290.a(a102467.a(Z.valueOf(n).add(1))));
  }
}
