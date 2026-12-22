package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000961;
import irvine.oeis.a057.A057820;

/**
 * A184830 a(n) = largest k such that A000961(n+1) = A000961(n) + (A000961(n) mod k), or 0 if no such k exists.
 * @author Gregory Morse
 */
public class A184830 extends LambdaSequence {

  /** Construct the sequence. */
  public A184830() {
    this(DirectSequence.forceCreate(1, new A000961()), DirectSequence.forceCreate(1, new A057820()));
  }

  private A184830(final DirectSequence a000961, final DirectSequence a057820) {
    super(1, n ->
      (a000961.a(Z.valueOf(n)).compareTo(a057820.a(Z.valueOf(n))
        .multiply(2)) > 0) ? a000961.a(Z.valueOf(n)).subtract(a057820.a(Z.valueOf(n))) : Z.ZERO);
  }
}
