package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000040;

/**
 * A107932 Numbers n such that n and n-th prime have only one common digit = 1.
 * @author Gregory Morse
 */
public class A107932 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A107932() {
    super(1, 1, new A000040(), (k, p) -> (Functions.SYNDROME.i(k) & Functions.SYNDROME.i(p)) == 2);
  }
}
