package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A127273 Numbers n such that sum of the digits of n and of n+1 divides n + (n+1), n &gt;= 1.
 * @author Gregory Morse
 */
public class A127273 extends FilterSequence {

  /** Construct the sequence. */
  public A127273() {
    super(1, new A000027(), n -> n.multiply2().add(1).mod(Functions.DIGIT_SUM.z(n).add(Functions.DIGIT_SUM.z(n.add(1)))).isZero());
  }
}
