package irvine.oeis.a116;

import irvine.math.z.QuadraticFibonacci;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A116514 a(1) = 1; thereafter a(n) = (p - (5|p)) divided by the smallest m such that p divides Fibonacci(m), where p is the n-th prime and (5|p) is the Legendre symbol.
 * @author Gregory Morse
 */
public class A116514 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A116514() {
    super(1, new A000040(), p -> Z.TWO.equals(p) ? Z.ONE : p.subtract(QuadraticFibonacci.discriminantSymbol(1, p)).divide(QuadraticFibonacci.primeRank(1, p)));
  }
}
