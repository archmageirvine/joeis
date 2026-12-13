package irvine.oeis.a354;

import irvine.math.z.QuadraticFibonacci;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354443 a(n) = Fibonacci(n^n) mod n.
 * @author Gregory Morse
 */
public class A354443 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354443() {
    super(1, new A000027(), n -> QuadraticFibonacci.residue(1, n.modPow(n, QuadraticFibonacci.period(1, n)), n));
  }
}
