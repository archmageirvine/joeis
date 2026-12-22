package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000796;
import irvine.oeis.a010.A010889;

/**
 * A119505 The Pi-th digit of Pi where the digit value of 0 is interpreted as decimal 10.
 * @author Gregory Morse
 */
public class A119505 extends LambdaSequence {

  /** Construct the sequence. */
  public A119505() {
    this(DirectSequence.forceCreate(1, new A000796()), DirectSequence.forceCreate(0, new A010889()));
  }

  private A119505(final DirectSequence a000796, final DirectSequence a010889) {
    super(1, n -> a000796.a(a010889.a(a000796.a(Z.valueOf(n)).add(9))));
  }
}
