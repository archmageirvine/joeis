package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000788;
import irvine.oeis.a100.A100922;

/**
 * A243067 Integers from 0 to A000120(n)-1 followed by integers from 0 to A000120(n+1)-1 and so on, starting with n=1.
 * @author Gregory Morse
 */
public class A243067 extends LambdaSequence {

  /** Construct the sequence. */
  public A243067() {
    this(DirectSequence.create(new A000788()), DirectSequence.forceCreate(0, new A100922()));
  }

  private A243067(final DirectSequence a000788, final DirectSequence a100922) {
    super(1, n ->
      Z.valueOf(n).subtract(a000788.a(a100922.a(Z.valueOf(n).subtract(1)).subtract(1)).add(1)));
  }
}
