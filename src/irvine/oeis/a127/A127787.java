package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A127787 Numbers n such that F(n) divides F(F(n)), where F(n) is a Fibonacci number.
 * @author Gregory Morse
 */
public class A127787 extends FilterSequence {

  /** Construct the sequence. */
  public A127787() {
    super(1, new A000027(), n -> Z.TWO.equals(n) || Functions.FIBONACCI.z(n).mod(n).isZero());
  }
}
