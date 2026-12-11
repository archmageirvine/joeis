package irvine.oeis.a390;

import irvine.math.partition.PrimeIndexOrder;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A390363 Sum of the two greatest prime indices of n, or 0 if n is 1 or a prime number.
 * @author Gregory Morse
 */
public class A390363 extends LambdaSequence {

  /** Construct the sequence. */
  public A390363() {
    super(1, n -> {
      final PrimeIndexOrder p = new PrimeIndexOrder(Z.valueOf(n));
      return p.greatestTwo();
    });
  }
}
