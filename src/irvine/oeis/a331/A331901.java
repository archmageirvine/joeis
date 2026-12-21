package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a219.A219107;

/**
 * A331901 Number of compositions (ordered partitions) of the n-th prime into distinct prime parts.
 * @author Gregory Morse
 */
public class A331901 extends LambdaSequence {

  /** Construct the sequence. */
  public A331901() {
    this(DirectSequence.create(new A000040()), DirectSequence.forceCreate(0, new A219107()));
  }

  private A331901(final DirectSequence a000040, final DirectSequence a219107) {
    super(1, n -> a219107.a(a000040.a(Z.valueOf(n))));
  }
}
