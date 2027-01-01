package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A127852 Numbers n such that A118679(n) = 1.
 * @author Gregory Morse
 */
public class A127852 extends FilterSequence {

  /** Construct the sequence. */
  public A127852() {
    super(1, new A000027(), k -> Functions.FACTORIAL.z(k.add(1)).multiply2().mod(k.square().add(k.multiply(3)).subtract(2)).isZero());
  }
}
