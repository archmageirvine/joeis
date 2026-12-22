package irvine.oeis.a386;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005725;

/**
 * A386650 Product of first n quadrinomial coefficients (A005725) for n &gt; 0 with a(0) = 1.
 * @author Gregory Morse
 */
public class A386650 extends LambdaSequence {

  /** Construct the sequence. */
  public A386650() {
    this(DirectSequence.forceCreate(0, new A005725()));
  }

  private A386650(final DirectSequence a005725) {
    super(0, n -> Integers.SINGLETON.product(0, n, k -> a005725.a(Z.valueOf(k))));
  }
}
