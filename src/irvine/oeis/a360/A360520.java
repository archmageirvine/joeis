package irvine.oeis.a360;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a120.A120963;
import irvine.oeis.a341.A341711;

/**
 * A360520 a(n) = A120963(n) + A341711(floor(n/2)).
 * @author Gregory Morse
 */
public class A360520 extends LambdaSequence {

  /** Construct the sequence. */
  public A360520() {
    this(DirectSequence.forceCreate(0, new A120963()), DirectSequence.forceCreate(0, new A341711()));
  }

  private A360520(final DirectSequence a120963, final DirectSequence a341711) {
    super(0, n -> a120963.a(Z.valueOf(n)).add(a341711.a(new Q(n, 2).floor())));
  }
}
