package irvine.oeis.a229;

import irvine.math.z.QuadraticFibonacci;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A229466 Numbers k such that the period of Fibonacci numbers mod k is 3*(k+10).
 * @author Gregory Morse
 */
public class A229466 extends FilterSequence {

  /** Construct the sequence. */
  public A229466() {
    super(1, new A000027(), n -> QuadraticFibonacci.period(1, n).equals(n.add(10).multiply(3)));
  }
}
