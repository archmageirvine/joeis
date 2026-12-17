package irvine.oeis.a085;

import irvine.math.function.Functions;
import irvine.oeis.a059.A059930;

/**
 * A085451 Numbers n such that n and prime[n] together use only distinct digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A085451 extends A059930 {

  /** Construct the sequence. */
  public A085451() {
    super(n -> n, Functions.PRIME::l);
  }
}
