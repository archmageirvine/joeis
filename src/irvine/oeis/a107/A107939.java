package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000040;

/**
 * A107939 Numbers n such that n and n-th prime have only one common digit = 8.
 * @author Gregory Morse
 */
public class A107939 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A107939() {
    super(1, 1, new A000040(), (k, p) -> (Functions.SYNDROME.i(k) & Functions.SYNDROME.i(p)) == 256);
  }
}
