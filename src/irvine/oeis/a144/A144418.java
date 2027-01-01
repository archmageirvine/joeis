package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A144418 Nonnegative nonprime values (with repeats) of prime(n) - 2*n.
 * @author Gregory Morse
 */
public class A144418 extends FilterSequence {

  /** Construct the sequence. */
  public A144418() {
    super(1, new SimpleTransformSequence(new A000027(), k -> Functions.PRIME.z(k).subtract(k.multiply2())), k -> k.signum() >= 0 && !k.isProbablePrime());
  }
}
