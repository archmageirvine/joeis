package irvine.oeis.a122;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a096.A096535;

/**
 * A122276 If b(n-1) + b(n-2) &lt; n then a(n) = 0, otherwise a(n) = 1, where b(i) = A096535(i).
 * @author Gregory Morse
 */
public class A122276 extends LambdaSequence {

  /** Construct the sequence. */
  public A122276() {
    this(DirectSequence.forceCreate(0, new A096535()));
  }

  private A122276(final DirectSequence a096535) {
    super(2, n ->
      new Q(a096535.a(Z.valueOf(n).subtract(1)).add(a096535.a(Z.valueOf(n).subtract(2))), n).floor());
  }
}
