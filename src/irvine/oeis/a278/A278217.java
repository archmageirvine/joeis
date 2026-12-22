package irvine.oeis.a278;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.a075.A075157;

/**
 * A278217 Filter-sequence related to base-2 run-length encoding: a(n) = A046523(A075159(1+n)) = A046523(1+A075157(n)).
 * @author Gregory Morse
 */
public class A278217 extends LambdaSequence {

  /** Construct the sequence. */
  public A278217() {
    this(DirectSequence.create(new A046523()), DirectSequence.forceCreate(0, new A075157()));
  }

  private A278217(final DirectSequence a046523, final DirectSequence a075157) {
    super(0, n -> a046523.a(a075157.a(Z.valueOf(n)).add(1)));
  }
}
