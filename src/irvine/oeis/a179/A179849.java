package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A179849 Sum of prime p and next prime after p is divisible by 7.
 * @author Gregory Morse
 */
public class A179849 extends FilterSequence {

  /** Construct the sequence. */
  public A179849() {
    super(1, new A000040(), k -> k.add(Functions.NEXT_PRIME.z(k)).mod(7) == 0);
  }
}
