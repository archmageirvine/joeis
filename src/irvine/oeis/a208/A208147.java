package irvine.oeis.a208;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001511;

/**
 * A208147 Sequence generated from A089080.
 * @author Gregory Morse
 */
public class A208147 extends LambdaSequence {

  /** Construct the sequence. */
  public A208147() {
    this(DirectSequence.create(new A001511()));
  }

  private A208147(final DirectSequence a001511) {
    super(1, n ->
      Integers.SINGLETON.product(1, Z.TWO.multiply(n).subtract(2).longValueExact(),
        k -> a001511.a(Z.valueOf(k))));
  }
}
