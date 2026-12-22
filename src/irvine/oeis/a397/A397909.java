package irvine.oeis.a397;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a006.A006530;
import irvine.oeis.a112.A112141;

/**
 * A397909 Largest prime factor of 1 + (product of first n semiprimes).
 * @author Gregory Morse
 */
public class A397909 extends LambdaSequence {

  /** Construct the sequence. */
  public A397909() {
    this(DirectSequence.create(new A006530()), DirectSequence.forceCreate(0, new A112141()));
  }

  private A397909(final DirectSequence a006530, final DirectSequence a112141) {
    super(0, n -> a006530.a(a112141.a(Z.valueOf(n)).add(1)));
  }
}
