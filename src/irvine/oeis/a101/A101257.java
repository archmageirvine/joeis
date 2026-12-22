package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a033.A033676;
import irvine.oeis.a033.A033677;

/**
 * A101257 Remainder when the least divisor of n greater than or equal to the square root of n (A033677(n)) is divided by the greatest divisor of n less than or equal to the square root of n (A033676(n)).
 * @author Gregory Morse
 */
public class A101257 extends LambdaSequence {

  /** Construct the sequence. */
  public A101257() {
    this(DirectSequence.create(new A033676()), DirectSequence.forceCreate(1, new A033677()));
  }

  private A101257(final DirectSequence a033676, final DirectSequence a033677) {
    super(1, n -> a033677.a(Z.valueOf(n)).mod(a033676.a(Z.valueOf(n))));
  }
}
