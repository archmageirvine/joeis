package irvine.oeis.a253;

import irvine.math.z.QuadraticFibonacci;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A253806 One half of the maximal values of the length of the period for Fibonacci numbers modulo p (A001175(p)) for primes p &gt; 5, according to Wall's Theorems 6 and 7.
 * @author Gregory Morse
 */
public class A253806 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A253806() {
    super(1, new A000040().skip(3), p -> QuadraticFibonacci.discriminantSymbol(1, p) == 1 ? p.subtract(1).divide2() : p.add(1));
  }
}
