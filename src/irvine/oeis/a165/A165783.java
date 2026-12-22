package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000120;
import irvine.oeis.a002.A002326;

/**
 * A165783 a(n) = A002326(n-1) + A000120(A165781(n-1)).
 * @author Gregory Morse
 */
public class A165783 extends LambdaSequence {

  /** Construct the sequence. */
  public A165783() {
    this(DirectSequence.create(new A000120()), DirectSequence.create(new A002326()), DirectSequence.forceCreate(0, new A165781()));
  }

  private A165783(final DirectSequence a000120, final DirectSequence a002326, final DirectSequence a165781) {
    super(1, n ->
      a002326.a(Z.valueOf(n).subtract(1)).add(a000120.a(a165781.a(Z.valueOf(n).subtract(1)))));
  }
}
