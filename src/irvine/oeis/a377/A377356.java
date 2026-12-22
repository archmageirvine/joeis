package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a002.A002110;
import irvine.oeis.a099.A099795;

/**
 * A377356 a(n) = Product{i = 1..(n-1)} prime(i)^e_i, where prime(i)^e_i is the smallest power of prime(i) which exceeds prime(n).
 * @author Gregory Morse
 */
public class A377356 extends LambdaSequence {

  /** Construct the sequence. */
  public A377356() {
    this(DirectSequence.create(new A002110()), DirectSequence.create(new A099795()));
  }

  private A377356(final DirectSequence a002110, final DirectSequence a099795) {
    super(1, n -> a002110.a(Z.valueOf(n).subtract(1)).multiply(a099795.a(Z.valueOf(n))));
  }
}
