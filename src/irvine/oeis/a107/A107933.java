package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000040;

/**
 * A107933 Numbers n such that n and n-th prime have only one common digit = 2.
 * @author Gregory Morse
 */
public class A107933 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A107933() {
    super(1, 1, new A000040(), (k, p) -> (Functions.SYNDROME.i(k) & Functions.SYNDROME.i(p)) == 4);
  }
}
