package irvine.oeis.a159;

import irvine.math.z.Fibonacci;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A159053 Indices n such that Fibonacci(n-3) is a multiple of n.
 * @author Gregory Morse
 */
public class A159053 extends FilterSequence {

  /** Construct the sequence. */
  public A159053() {
    super(1, new A000027(), n -> n.equals(Z.ONE) || (n.compareTo(Z.TWO) > 0 && Fibonacci.fibonacci(n.subtract(3), n).isZero()));
  }
}
