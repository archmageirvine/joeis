package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000108;
import irvine.oeis.a054.A054391;

/**
 * A326249 Number of capturing set partitions of {1..n} that are not nesting.
 * @author Gregory Morse
 */
public class A326249 extends LambdaSequence {

  /** Construct the sequence. */
  public A326249() {
    this(DirectSequence.create(new A000108()), DirectSequence.forceCreate(0, new A054391()));
  }

  private A326249(final DirectSequence a000108, final DirectSequence a054391) {
    super(0, n -> a000108.a(Z.valueOf(n)).subtract(a054391.a(Z.valueOf(n))));
  }
}
