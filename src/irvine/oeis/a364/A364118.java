package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A364118 a(n) = 3*A364114(n) - 11*A364114(n-1).
 * @author Gregory Morse
 */
public class A364118 extends LambdaSequence {

  /** Construct the sequence. */
  public A364118() {
    this(DirectSequence.forceCreate(0, new A364114()));
  }

  private A364118(final DirectSequence a364114) {
    super(1, n ->
      a364114.a(Z.valueOf(n)).multiply(3).subtract(a364114.a(Z.valueOf(n).subtract(1)).multiply(11)));
  }
}
