package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.a072.A072649;
import irvine.oeis.a166.A166012;

/**
 * A138606 List first F(1) odd numbers, then first F(2) even numbers (starting from 2), then the next F(3) odd numbers, then the next F(4) even numbers, etc., where F(n) = A000045(n), the n-th Fibonacci number.
 * @author Gregory Morse
 */
public class A138606 extends LambdaSequence {

  /** Construct the sequence. */
  public A138606() {
    this(DirectSequence.forceCreate(0, new A000045()), DirectSequence.forceCreate(1, new A072649()), DirectSequence.forceCreate(0, new A166012()));
  }

  private A138606(final DirectSequence a000045, final DirectSequence a072649, final DirectSequence a166012) {
    super(1, n ->
      a166012.a(a072649.a(Z.valueOf(n)).subtract(1)).add(Z.valueOf(n)
        .subtract(a000045.a(a072649.a(Z.valueOf(n)).add(1))).multiply(2)));
  }
}
